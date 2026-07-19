package com.project.backend;

//コントローラに送られる前、クライアント側にデータを返す前のフィルター動作

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
//import com.packt.cardatabase.service.JwtService;
import com.project.backend.service.JwtService;
import com.project.backend.service.UserDetailsServiceImpl;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@Component
public class AuthenticationFilter extends OncePerRequestFilter{
    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;//追加

    //コンストラクタ
    public AuthenticationFilter(JwtService jwtService,UserDetailsServiceImpl userDetailsService){
        this.jwtService =jwtService;
        this.userDetailsService = userDetailsService;//追加
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain filterChain) throws ServletException, java.io.IOException{
        String jws = request.getHeader(HttpHeaders.AUTHORIZATION);
        if(jws != null){
            String user = jwtService.getAuthUser(request);
            Authentication authentication = new UsernamePasswordAuthenticationToken(user,null,java.util.Collections.emptyList());
            SecurityContextHolder.getContext().setAuthentication(authentication);

            //AI提案のコード。これを使えば、@AuthenticationPrincipalでユーザー情報使えるかも
            // String username = jwtService.getAuthUser(request);
            // UserDetails userDetails = userDetailsService.loadUserByUsername(username); // ← LoginUserを取得
            // Authentication authentication =new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
            // SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        filterChain.doFilter(request, response);
    }
}
