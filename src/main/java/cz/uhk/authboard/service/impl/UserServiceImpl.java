package cz.uhk.authboard.service.impl;

import cz.uhk.authboard.api.dto.request.UserRegisterRequest;
import cz.uhk.authboard.api.dto.response.UserResponseDto;
import cz.uhk.authboard.api.mapper.UserMapper;
import cz.uhk.authboard.data.entity.User;
import cz.uhk.authboard.data.enums.Role;
import cz.uhk.authboard.data.repository.UserRepository;
import cz.uhk.authboard.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public UserResponseDto register(UserRegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email address already in use");
        }
        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        User savedUser = userRepository.save(user);
        return userMapper.toResponseDto(savedUser);
    }


    @Override
    public List<UserResponseDto> getUsers() {
        List<User> users = userRepository.findAll();
        return users.stream().map(userMapper::toResponseDto).toList();
    }
}
