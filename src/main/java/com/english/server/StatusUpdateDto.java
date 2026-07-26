package com.english.server;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatusUpdateDto {

    private String status; // 프론트엔드의 status ("정회원", "준회원", "휴면" 등)와 매칭


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}