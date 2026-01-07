package cz.uhk.authboard.api.controller;

import cz.uhk.authboard.api.dto.response.UserResponseDto;
import cz.uhk.authboard.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/demo")
@RequiredArgsConstructor
public class Demo {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> demo() {
        List<UserResponseDto> users = userService.getUsers();
        return ResponseEntity.ok(users);
    }
}
