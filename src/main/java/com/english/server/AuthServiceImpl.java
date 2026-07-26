package com.english.server;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository = null;
    private final JwtUtil jwtUtil = new JwtUtil();
    private final PasswordEncoder passwordEncoder = null;

    @Override
    @Transactional(readOnly = true)
    public LoginResponse login(String loginId, String password) {

        // 사용자 ID로 유저 조회
        User user = userRepository.findByLoginId(loginId)
                .orElseThrow(() -> new RuntimeException("아이디 또는 비밀번호가 일치하지 않습니다."));

        // 비밀번호 일치 여부 확인
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("비밀번호가 일치하지 않습니다.");
        }

        // 계정 상태 확인
        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new RuntimeException("승인이 필요하거나 비활성화된 계정입니다.");
        }

//        String token = jwtUtil.createToken(user.getUserId(), user.getLoginId(), user.getRole());
        return new LoginResponse();
    }
}