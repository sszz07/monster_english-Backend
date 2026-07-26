package com.english.server;

public enum UserStatus {
    ACTIVE,
    PENDING,
    INACTIVE, // 💡 여기에 디비랑 똑같이 INACTIVE를 추가해 줍니다!
    DELETED   // (만약 디비에 DELETED를 추가할 예정이 아니라면 제거하거나, 디비 enum에도 'DELETED'를 추가해 주셔야 합니다.)
}