package com.english.server;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminUserDeleteDto {

    // 💡 프론트엔드에서 넘겨줄 유저 ID를 안전하게 담는 그릇입니다.
    private Long userId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}