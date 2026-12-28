package com.grepp.hexagonal.user.dto;

public record UserCreateRequest(
        String name,
        String email,
        String address,
        String regId
) {
}