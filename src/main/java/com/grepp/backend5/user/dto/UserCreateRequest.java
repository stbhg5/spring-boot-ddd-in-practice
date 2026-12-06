package com.grepp.backend5.user.dto;

public record UserCreateRequest(
        String name,
        String email,
        String address,
        String regId
) {
}