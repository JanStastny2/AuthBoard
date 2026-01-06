package cz.uhk.authboard.api.mapper;

import cz.uhk.authboard.api.dto.request.UserRegisterRequest;
import cz.uhk.authboard.api.dto.response.UserResponseDto;
import cz.uhk.authboard.data.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponseDto toResponseDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    public User toEntity(UserRegisterRequest dto) {
        return User.builder()
                .email(dto.email())
                .name(dto.name())
                .password(dto.password())
                .build();
    }
}
