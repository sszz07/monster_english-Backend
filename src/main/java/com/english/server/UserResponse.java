package com.english.server;


import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UserResponse {

    private Long userId;
    private String username;
    private String loginId;
    private String tel;
    private String status;
    private UserRole role;
    private String timezone;
    private String teacherId;
    private String schoolLevel;
    private Integer grade;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm", timezone = "UTC")
    private LocalDateTime createdAt;

    // Entity를 DTO로 변환하는 생성자
    public UserResponse(User user) {
        this.userId = user.getUserId();
        this.username = user.getUsername();
        this.loginId = user.getLoginId();
        this.tel = user.getTel();
        this.status = user.getStatus().name();
        this.role = user.getRole();
        this.timezone = user.getTimezone();
        this.teacherId = user.getTeacherName();
        this.schoolLevel = user.getSchoolLevel();
        this.grade = user.getGrade();
    }
}