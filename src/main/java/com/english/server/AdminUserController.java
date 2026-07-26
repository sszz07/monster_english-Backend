package com.english.server;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final AdminUserService adminUserService = new AdminUserService();

    /**
     * 0. 회원 전체 목록 조회 API 
     */
    @GetMapping("/all")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<User> users = adminUserService.getAllUsers();

        List<UserResponse> responseList = users.stream()
                .map(UserResponse::new)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    /**
     * 1. 강사 배정 실시간 업데이트 API
     */
    @PatchMapping("/{userId}/teacher")
    public ResponseEntity<Void> updateAssignedTeacher(
            @PathVariable("userId") Long userId,
            @RequestBody TeacherUpdateDto dto) {

        adminUserService.updateTeacher(userId, dto.getTeacherId());
        return ResponseEntity.ok().build();
    }

    /**
     * 2. 회원 상태 실시간 업데이트 API
     */
    @PatchMapping("/{userId}/status")
    public ResponseEntity<Void> updateUserStatus(
            @PathVariable("userId") Long userId,
            @RequestBody StatusUpdateDto dto) {

        adminUserService.updateStatus(userId, dto.getStatus());
        return ResponseEntity.ok().build();
    }

    /**
     * 🔥 [새로 추가된 기능] 3. 회원 탈퇴 및 데이터 영구 삭제 API
     * 주소: [POST] /api/admin/users/{userId}/withdraw
     */
    @PostMapping("/withdraw")
    public ResponseEntity<Void> withdrawUser(@RequestBody AdminUserDeleteDto dto) {
        adminUserService.withdrawUser(dto.getUserId());
        return ResponseEntity.ok().build();
    }
}