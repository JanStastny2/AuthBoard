package cz.uhk.authboard.api.dto.request;

public record UserRegisterRequest (String name, String email, String password) {
}
