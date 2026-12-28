package com.grepp.backend5.user.dto;

public record UserUpdateRequest(
        String name,
        String email,
        String address,
        String modifyId
) {
}