package com.grepp.monolithic.user.service;

import com.grepp.monolithic.user.domain.User;
import com.grepp.monolithic.user.dto.UserCreateRequest;
import com.grepp.monolithic.user.dto.UserUpdateRequest;

import java.util.List;

public interface UserService {

    /**
     * 사용자 생성
     * @param request
     * @return User
     */
    User create(UserCreateRequest request);

    /**
     * 사용자ID로 조회
     * @param id
     * @return User
     */
    User getById(Long id);

    /**
     * 사용자 이메일로 조회
     * @param Email
     * @return User
     */
    User getByEmail(String Email);

    /**
     * 전체 사용자 조회
     * @return List
     */
    List<User> getAll();

    /**
     * 사용자 수정
     * @param id
     * @param request
     * @return User
     */
    User update(Long id, UserUpdateRequest request);

    /**
     * 사용자 삭제
     * @param id
     */
    void delete(Long id);

}