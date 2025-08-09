package com.backend.medassist.dto.response;

import lombok.Data;

@Data
public class GetUserByIdResponse {
    private String name;
    private String dob;
    private String email;
    private String mobile;
    private String bloodgroup;

    public GetUserByIdResponse(String name, String dob, String email, String mobile, String bloodgroup) {
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.mobile = mobile;
        this.bloodgroup = bloodgroup;
    }
    public GetUserByIdResponse() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getBloodgroup() {
        return bloodgroup;
    }

    public void setBloodgroup(String bloodgroup) {
        this.bloodgroup = bloodgroup;
    }
}
