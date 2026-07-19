package com.project.backend.web;

import com.project.backend.domain.LoginUser;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping; // Adress for Get request
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.annotation.AuthenticationPrincipal; //ログイン中のユーザー取得

//----jwtデコード試す
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

import java.security.Key;
//------

import com.project.backend.service.JwtService;
import org.springframework.web.bind.annotation.RequestParam;



import com.project.backend.domain.LoginUserRepository;
import java.util.Optional;//null以外の値が含まれている場合も含まれていない場合もあるコンテナ・オブジェクト

//開発中　これでできるか不明
@RestController
public class UserController {

    private final LoginUserRepository repository; 
    public UserController(LoginUserRepository repository){
        this.repository = repository;
    }
    
    @GetMapping("/auth/user/principal")
    public LoginUser getUser(@AuthenticationPrincipal(errorOnInvalidType=true) UserDetails user){
        return (LoginUser) user;
    }

    // ヘッダーからAuthorizationキーからjwtトークン取得しデコードする方式
    @GetMapping("/auth/user/ket/parse")
    public String getTest(@RequestHeader("Authorization") String jwt_token){
        return Jwts.parserBuilder() 
        .setSigningKey(JwtService.key)
        .build()
        .parseClaimsJws(jwt_token)
        .getBody()
        .getSubject();

        //return jwt_token;
    }

    @GetMapping("/auth/test")
    public String getTest(){
        return "test ok";
    }

    //これでユーザー情報取れるが、ユーザー名で探してる。emailで取れるようにしたい
    //あまりいいやり方ではない
    @GetMapping("/auth/user/get-function")
    public Optional<LoginUser> getMethodName(HttpServletRequest request) {
        JwtService jwst = new JwtService();
        String user = (String) jwst.getAuthUser(request);
        return repository.findByUsername(user);
        
    }
    
}
