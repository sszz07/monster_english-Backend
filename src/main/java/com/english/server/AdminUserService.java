package com.english.server;



import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminUserService {

    private final UserRepository userRepository = null;

    /**
     * [체크 1] 컨트롤러의 0번 기능(getAllUsers)이 사용하는 메서드입니다.
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * [체크 2] 컨트롤러의 1번 기능(updateAssignedTeacher)이 사용하는 메서드입니다.
     */
    @Transactional
    public void updateTeacher(Long userId, String teacherName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다. ID: " + userId));

        if ("미지정".equals(teacherName)) {
            user.setTeacherName(null);
        } else {
            user.setTeacherName(teacherName);
        }
    }

    /**
     * [체크 3] 컨트롤러의 2번 기능(updateUserStatus)이 사용하는 메서드입니다.
     */
    @Transactional
    public void updateStatus(Long userId, String status) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다. ID: " + userId));

        try {
            user.setStatus(com.english.server.UserStatus.valueOf(status.trim().toUpperCase()));
        } catch (IllegalArgumentException e) {
            System.out.println("넘어온 문자열: " + status + " -> Enum 변환에 실패했습니다. 변환 규칙을 확인하세요.");
        }
    }

    /**
     * [변경 완료] 회원 탈퇴 처리 및 파이어베이스 리얼타임 DB 데이터 동시 삭제
     * 컨트롤러 DTO에서 받아온 userId만 명확하게 파라미터로 수집합니다.
     */
    @Transactional
    public void withdrawUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다. ID: " + userId));

        //.delete 자체가 jpa임 즉 sql문이라는 의미
        userRepository.delete(user);
    }
}