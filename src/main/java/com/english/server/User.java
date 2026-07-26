package com.english.server;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(name = "login_id", nullable = false, length = 100, unique = true)
    private String loginId;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 20)
    private String tel;

    @Column(length = 10)
    private String gender; // male, female

    @Enumerated(value = EnumType.STRING)
    private UserRole role;

    @Enumerated(value = EnumType.STRING)
    private UserStatus status;

    // 학생 전용 정보
    @Column(length = 100)
    private String schoolName;

    @Column(length = 20)
    private String schoolLevel; // elementary, middle, high

    private Integer grade; // int 타입 학년

    // 💡 [추가 포인트] 실제 디비의 강사 컬럼(VARCHAR)과 매칭될 필드를 추가합니다!
    @Column(name = "teacher", length = 100)
    private String teacherName;

    private String userGubun; // user_gubun으로 자동 매핑됨
    private String learningStatus; // learning_status로 automatic 매핑됨

    @Column(length = 50)
    @Builder.Default
    private String timezone = "Asia/Seoul";

    private Integer registration;

    // ==========================================
    // 비즈니스 로직 및 수정 메서드
    // ==========================================

    public void updatePassword(String newPassword) {
        this.password = newPassword;
    }

    public void updateTel(String newTel) {
        this.tel = newTel;
    }

    public void updateTimezone(String newTimezone) {
        this.timezone = newTimezone;
    }

    // 성별 수정
    public void updateGender(String gender) {
        this.gender = gender;
    }

    // 학교 및 학년 정보 수정
    public void updateSchoolInfo(String schoolName, String schoolLevel, Integer grade) {
        this.schoolName = schoolName;
        this.schoolLevel = schoolLevel;
        this.grade = grade;
    }

    // 회원 탈퇴 처리
    public void withdraw() {
        if (this.status == UserStatus.DELETED) {
            throw new IllegalStateException("이미 탈퇴한 사용자입니다.");
        }
        this.status = UserStatus.DELETED;
        this.tel = "-";
        this.password = "-";
        this.schoolName = null;
    }

    // 관리자 가입 승인
    public void approve(UserRole role) {
        if (this.status == UserStatus.ACTIVE) {
            throw new IllegalStateException("이미 활성화된 사용자");
        }
        this.role = role;
        this.status = UserStatus.ACTIVE;
    }

    // 회원 삭제 (관리자용)
    public void deleteByAdmin() {
        if (this.status == UserStatus.DELETED) {
            throw new IllegalStateException("이미 삭제 처리된 사용자입니다.");
        }
        this.status = UserStatus.DELETED;
        this.tel = null;
        this.password = "deleted_by_admin_password";
    }

    // ==========================================
    // 명시적 Getter 메서드 (Lombok 미동작 대응)
    // ==========================================

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getLoginId() {
        return loginId;
    }

    public String getPassword() {
        return password;
    }

    public String getTel() {
        return tel;
    }

    public String getGender() {
        return gender;
    }

    public UserRole getRole() {
        return role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public String getSchoolLevel() {
        return schoolLevel;
    }

    public Integer getGrade() {
        return grade;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public String getUserGubun() {
        return userGubun;
    }

    public String getLearningStatus() {
        return learningStatus;
    }

    public String getTimezone() {
        return timezone;
    }

    public Integer getRegistration() {
        return registration;
    }

    // ==========================================
    // 명시적 Setter 메서드 (Lombok 미동작 대응)
    // ==========================================

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setSchoolLevel(String schoolLevel) {
        this.schoolLevel = schoolLevel;
    }

    public void setGrade(Integer grade) {
        this.grade = grade;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public void setUserGubun(String userGubun) {
        this.userGubun = userGubun;
    }

    public void setLearningStatus(String learningStatus) {
        this.learningStatus = learningStatus;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public void setRegistration(Integer registration) {
        this.registration = registration;
    }

	public static Object builder() {
		// TODO Auto-generated method stub
		return null;
	}
}