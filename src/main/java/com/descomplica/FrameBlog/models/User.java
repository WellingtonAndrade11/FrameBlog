package com.descomplica.FrameBlog.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import org.springframework.data.annotation.Id;

@Entity
@Table(name = "User")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;

    private String name;

    private String email;

    private String password;

    private String RoleEnum;

    public User() {

    }

    public User(final Long userId,final String name, final String email, final String password, final String roleEnum) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        RoleEnum = roleEnum;

    }


    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRoleEnum() {
        return RoleEnum;
    }

    public void setRoleEnum(String roleEnum) {
        RoleEnum = roleEnum;
    }

    public String getRole() {
    }
}
