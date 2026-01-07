package cz.uhk.authboard.service;

import cz.uhk.authboard.api.dto.request.UserRegisterRequest;
import cz.uhk.authboard.api.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {

    public UserResponseDto register(UserRegisterRequest request);

    public List<UserResponseDto> getUsers();
}
