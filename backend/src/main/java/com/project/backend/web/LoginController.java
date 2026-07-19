package com.project.backend.web;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.backend.domain.AccountCredentails;//レコード
import com.project.backend.service.JwtService;

@RestController
public class LoginController {
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    public LoginController(JwtService jwtService,AuthenticationManager authenticationManager){
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public ResponseEntity<?> getToken(@RequestBody AccountCredentails credentails) {
        UsernamePasswordAuthenticationToken creds = new UsernamePasswordAuthenticationToken(credentails.username(),credentails.password());
        Authentication auth = authenticationManager.authenticate(creds);
        String jwts = jwtService.getToken(auth.getName());//ユーザーの名前を取得？メールに変更できないか？

        return ResponseEntity.ok()
            .header(HttpHeaders.AUTHORIZATION, "Bearer" + jwts)
            .header(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, "Authorization")
            //.header(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS,"Authorization")
            .build();     
    }


    //メールアドレスでログイン
    @PostMapping("/login-email")
    public ResponseEntity<?> getTokenByEmail(@RequestBody AccountCredentails credentails) {
        UsernamePasswordAuthenticationToken creds = new UsernamePasswordAuthenticationToken(credentails.email(),credentails.password());
        Authentication auth = authenticationManager.authenticate(creds);

        //jwtトークン生成
        String jwts = jwtService.getToken(auth.getName());

        return ResponseEntity.ok()
            .header(HttpHeaders.AUTHORIZATION, "Bearer" + jwts)
            .header(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, "Authorization")
            .build();     
    }
    
}
