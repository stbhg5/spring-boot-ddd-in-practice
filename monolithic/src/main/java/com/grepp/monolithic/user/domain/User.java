package com.grepp.monolithic.user.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "\"users\"", schema = "public")
public class User {

    // CREATE SEQUENCE users_seq START WITH 1 INCREMENT BY 50;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "users_seq")
    @SequenceGenerator(name = "users_seq", sequenceName = "users_seq", allocationSize = 50)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 200)
    private String address;

    @Column(name = "reg_id", nullable = false)
    private String regId;

    @Column(name = "reg_dt", nullable = false)
    private LocalDateTime regDt;

    @Column(name = "modify_id", nullable = false)
    private String modifyId;

    @Column(name = "modify_dt", nullable = false)
    private LocalDateTime modifyDt;

    protected User() {}   // JPA 기본 생성자

    private User(
            String name,
            String email,
            String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public static User create(
            String name,
            String email,
            String address,
            String regId) {
        User user = new User(name, email, address);
        user.regId = regId;
        user.modifyId = regId;
        return user;
    }

    public void update(
            String name,
            String email,
            String address,
            String modifyId) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.modifyId = modifyId;
    }

    @PrePersist
    public void onCreate() {
        if (regId == null) {
            regId = UUID.randomUUID().toString();
        }
        if (modifyId == null) {
            modifyId = regId;
        }
        if (regDt == null) {
            regDt = LocalDateTime.now();
        }
        if (modifyDt == null) {
            modifyDt = regDt;
        }
    }

    @PreUpdate
    public void onUpdate() {
        modifyDt = LocalDateTime.now();
        if (modifyId == null) {
            modifyId = regId;
        }
    }

}