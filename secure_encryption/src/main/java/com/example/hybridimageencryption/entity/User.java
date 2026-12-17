package com.example.hybridimageencryption.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * Maps the existing {@code users} table (MySQL 5.0).
 *
 * <pre>
 * user_id    int auto_increment PK
 * full_name  varchar(255) NOT NULL
 * email      varchar(255) NOT NULL
 * mobile     varchar(20)  NOT NULL
 * username   varchar(100) NOT NULL UNIQUE
 * password   varchar(255) NOT NULL
 * role       varchar(20)  NOT NULL   (OWNER / REQUEST_USER)
 * status     varchar(20)  NOT NULL   (PENDING / ACTIVE / BLOCKED)
 * </pre>
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "mobile", nullable = false)
    private String mobile;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "role", nullable = false)
    private String role;

    @Column(name = "status", nullable = false)
    private String status;

    public User() {
    }

    public User(String fullName, String email, String mobile,
                String username, String password, String role, String status) {
        this.fullName = fullName;
        this.email = email;
        this.mobile = mobile;
        this.username = username;
        this.password = password;
        this.role = role;
        this.status = status;
    }

    /** Convenience used by JSPs: {@code ${user.isOwner()}} etc. are not needed, but
     *  {@code isActive()} is handy for badge rendering. */
    @Transient
    public boolean isActive() {
        return status != null && status.equalsIgnoreCase("ACTIVE");
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
