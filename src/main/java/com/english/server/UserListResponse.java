package com.english.server; 


import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class UserListResponse {
    private String loginId;
    private LocalDateTime createdAt;
    private String role;
    private String status;
    private String username;
    private String schoolLevel;
    private Integer grade;
    private String userGubun;
    private Integer registration;
    private String learningStatus;

    public UserListResponse(User user) {
        // User 엔티티의 필드명(id)과 타입(Enum)에 맞춰서 매핑합니다.
        this.loginId = user.getLoginId();
//        this.createdAt = user.getCreatedAt();

        // Enum 타입은 .name()을 통해 문자열로 변환하여 클라이언트에 보냅니다.
        this.role = user.getRole() != null ? user.getRole().name() : null;
        this.status = user.getStatus() != null ? user.getStatus().name() : null;

        this.username = user.getUsername();
        this.schoolLevel = user.getSchoolLevel();
        this.grade = user.getGrade();

        // User 엔티티에 새로 추가한 필드들
        this.userGubun = user.getUserGubun();
        this.registration = user.getRegistration();
        this.learningStatus = user.getLearningStatus();
    }
}