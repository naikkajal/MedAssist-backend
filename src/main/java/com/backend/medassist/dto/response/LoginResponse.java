package com.backend.medassist.dto.response;

public class LoginResponse {
    private String userid;
    private String name;

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LoginResponse(String userid, String name) {
        this.userid = userid;
        this.name = name;
    }
}
