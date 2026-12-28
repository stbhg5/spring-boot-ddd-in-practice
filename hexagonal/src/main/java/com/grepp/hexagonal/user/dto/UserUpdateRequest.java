package com.grepp.hexagonal.user.dto;

public record UserUpdateRequest(
        String name,
        String email,
        String address,
        String modifyId
) {
}