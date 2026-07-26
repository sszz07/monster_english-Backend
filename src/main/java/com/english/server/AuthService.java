package com.english.server;

public interface AuthService {

    // 로그인
    LoginResponse login(String loginId, String password);
}