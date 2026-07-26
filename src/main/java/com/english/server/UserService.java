package com.english.server;

import java.util.List;

public interface UserService {

    // 가입 요청
    UserResponse signup(UserRequest request);

    // 회원 수정
    UserResponse updateUser(Long userId, UserRequest userRequest);

    // 비밀번호 컨펌용
    User findUserByLoginId(String loginId);

    // 프로필 조회
    UserResponse findMyProfile(Long userId);

    // 회원 탈퇴
    void withdraw(Long userId);

    //아이디 중복확인
    boolean isLoginIdAvailable(String loginId);

    //아이디 찾기
    String findLoginIdByNameAndTel(String username, String tel);
}