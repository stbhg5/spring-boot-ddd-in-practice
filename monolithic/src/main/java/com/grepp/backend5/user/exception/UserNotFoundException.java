package com.grepp.backend5.user.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(Long id) {
        super("User not found. id=" + id);
    }

    public UserNotFoundException(String email) {
        super("User not found. email=" + email);
    }

}