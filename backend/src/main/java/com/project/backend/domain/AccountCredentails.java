package com.project.backend.domain;

//LoginControllerで使用する。フォームのパラメータになる
//emailでログインしたいのでemailフィールド追加
public record AccountCredentails(String username, String password, String email) {
    
}
