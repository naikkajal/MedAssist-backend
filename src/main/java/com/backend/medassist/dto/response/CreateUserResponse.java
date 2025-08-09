package com.backend.medassist.dto.response;

public class CreateUserResponse {
    private String userid;

    public CreateUserResponse(String userid) {
        this.userid = userid;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }
}
