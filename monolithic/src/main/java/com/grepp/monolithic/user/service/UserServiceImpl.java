package com.grepp.monolithic.user.service;

import com.grepp.monolithic.user.domain.User;
import com.grepp.monolithic.user.dto.UserCreateRequest;
import com.grepp.monolithic.user.dto.UserUpdateRequest;
import com.grepp.monolithic.user.exception.UserNotFoundException;
import com.grepp.monolithic.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public User create(UserCreateRequest request) {
        User user = User.create(
                request.name(),
                request.email(),
                request.address(),
                request.regId()
        );
        return userRepository.save(user);
    }

    @Override
    public User getById(Long id) {
        return findByIdOrThrow(id);
    }

    @Override
    public User getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public User update(Long id, UserUpdateRequest request) {
        User user = findByIdOrThrow(id);
        user.update(
                request.name(),
                request.email(),
                request.address(),
                request.modifyId()
        );
        return user;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        User user = findByIdOrThrow(id);
        userRepository.delete(user);
    }

    private User findByIdOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

}