package com.backend.medassist.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "users")
@Builder
public class Users {
    @Id
    private String userid;
    private String name;
    private String password;
    private String dob;
    private String email;
    private String mobile;
    private String bloodgroup;

    public String getUserid() {
        return userid;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getMobile() {
        return mobile;
    }

    public String getDob() {
        return dob;
    }

    public String getBloodgroup() {
        return bloodgroup;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setBloodgroup(String bloodgroup) {
        this.bloodgroup = bloodgroup;
    }

    public Users(String userid, String name, String password, String dob, String email, String mobile, String bloodgroup) {
        this.userid = userid;
        this.name = name;
        this.password = password;
        this.dob = dob;
        this.email = email;
        this.mobile = mobile;
        this.bloodgroup = bloodgroup;
    }
    public Users() {
    }
}
