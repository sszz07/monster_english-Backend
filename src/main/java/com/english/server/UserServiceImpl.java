package com.english.server;


import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;

@Service
@Slf4j
@RequiredArgsConstructor
@Builder
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository = null;
    private final PasswordEncoder passwordEncoder = null;

    // 가입 요청
//    @Override
//    @Transactional
//    public UserResponse signup(UserRequest request) {

        // ID 중복 검사
//        if (userRepository.findByLoginId(request.getLoginId()).isPresent()) {
//            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
//        }

//        User newUser = User.builder()
//                .username(request.getUsername())
//                .loginId(request.getLoginId())
//                .password(passwordEncoder.encode(request.getPassword()))
//                .tel(request.getTel())
//                .gender(request.getGender())
//                .role(UserRole.valueOf(request.getRole().toUpperCase()))
//                .status(UserStatus.PENDING)
//                .timezone(request.getTimezone())
//                .schoolName(request.getSchoolName())
//                .schoolLevel(request.getSchoolLevel())
//                .grade(request.getGrade())
//                .build();

//        User savedUser = userRepository.save(newUser);
//        return new UserResponse(savedUser);
//    }

    // 정보 수정
    @Override
    @Transactional
    public UserResponse updateUser(Long userId, UserRequest userRequest) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("유저가 존재하지 않습니다 : " + userId));

        if (userRequest.getPassword() != null && !userRequest.getPassword().isEmpty()) {
            String encodedPassword = passwordEncoder.encode(userRequest.getPassword());
            existingUser.updatePassword(encodedPassword);
        }

        if (userRequest.getTel() != null) {
            existingUser.updateTel(userRequest.getTel());
        }
        if (userRequest.getTimezone() != null && !userRequest.getTimezone().isEmpty()) {
            existingUser.updateTimezone(userRequest.getTimezone());
        }
        return new UserResponse(existingUser);
    }

    @Override
    @Transactional(readOnly = true)
    public User findUserByLoginId(String loginId) {

        return userRepository.findByLoginId(loginId)
                .orElseThrow(() -> new EntityNotFoundException("해당 유저를 찾을 수 없음 : " + loginId));
    }

    // 프로필 조회
    @Override
    @Transactional(readOnly = true)
    public UserResponse findMyProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("사용자를 찾을 수 없습니다."));

        return new UserResponse(user);
    }

    // 회원 탈퇴
    @Override
    @Transactional
    public void withdraw(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("사용자를 찾을 수 없습니다."));

        if (user.getStatus() == UserStatus.DELETED) {
            throw new IllegalStateException("이미 탈퇴한 사용자입니다.");
        }

        // User Entity에서 탈퇴 처리
        user.withdraw();
    }


    //아이디 중복확인
    @Override
    @Transactional(readOnly = true)
    public boolean isLoginIdAvailable(String loginId) {
        // userRepository에서 해당 아이디가 존재하는지 확인
        // 존재하지 않아야(! 사용 가능하므로 느낌표를 붙임) true를 반환
        return !userRepository.existsByLoginId(loginId);
    }


    // 이름과 연락처로 아이디 찾기
    @Override
    @Transactional(readOnly = true)
    public String findLoginIdByNameAndTel(String username, String tel) {
        // 1. 이름과 번호로 유저 조회
        User user = userRepository.findByUsernameAndTel(username, tel)
                .orElseThrow(() -> new EntityNotFoundException("일치하는 회원 정보가 없습니다."));

        // 2. 마스킹 함수(maskLoginId)를 거치지 않고 원본 그대로 반환
        // return maskLoginId(user.getLoginId());  <-- 이 줄을 아래처럼 수정
        return user.getLoginId();
    }

	@Override
	public UserResponse signup(UserRequest request) {
		// TODO Auto-generated method stub
		return null;
	}
}
