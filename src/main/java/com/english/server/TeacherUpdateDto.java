package com.english.server;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TeacherUpdateDto {

    private String teacherId; 

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }
}