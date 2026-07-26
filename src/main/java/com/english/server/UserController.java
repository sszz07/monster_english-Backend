package com.english.server;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import jakarta.persistence.EntityNotFoundException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService = null;

    // 가입 요청
    @PostMapping("/signup")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        UserResponse savedUser = userService.signup(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedUser);
    }

    // 회원 수정
    @PatchMapping(("/me"))
    public ResponseEntity<UserResponse> editUser(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody UserRequest request) {

        Long currentUserId = userDetails.getUserId();
        UserResponse updatedUser = userService.updateUser(currentUserId, request);
       
        return ResponseEntity.ok(updatedUser);
    }

    // 프로필 조회
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMyProfile(@AuthenticationPrincipal UserDetailsImpl userDetails) {

        Long currentUserId = userDetails.getUserId();
        UserResponse myInfo = userService.findMyProfile(currentUserId);

        return ResponseEntity.ok(myInfo);
    }

    // 회원 탈퇴
    @DeleteMapping("/me")
    public ResponseEntity<Void> withdraw(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        Long currentUserId = userDetails.getUserId();

        try {
            userService.withdraw(currentUserId);
        

            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
           
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        } catch (Exception e) {
           
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }


    @GetMapping("/check-id")
    public ResponseEntity<?> checkDuplicateId(@RequestParam("userId") String loginId) {
     

        // 서비스에서 해당 아이디가 존재하는지 체크 (존재하지 않아야 사용 가능)
        boolean isAvailable = userService.isLoginIdAvailable(loginId);

        // 리액트에서 response.data.isAvailable로 받고 있으므로 맵 형태로 반환
        return ResponseEntity.ok(java.util.Collections.singletonMap("isAvailable", isAvailable));
    }


    // 아이디 찾기
    @PostMapping("/find-id")
    public ResponseEntity<?> findLoginId(@RequestBody UserRequest request) {

        try {
            // 서비스를 통해 아이디 찾기 실행
            String foundId = userService.findLoginIdByNameAndTel(request.getUsername(), request.getTel());

            // 찾은 아이디를 맵 형태로 반환 (JSON: { "loginId": "user***@monster.com" })
            return ResponseEntity.ok(java.util.Collections.singletonMap("loginId", foundId));

        } catch (EntityNotFoundException e) {
            
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}