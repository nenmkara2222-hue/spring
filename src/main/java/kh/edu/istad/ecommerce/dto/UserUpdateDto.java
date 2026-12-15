package kh.edu.istad.ecommerce.dto;

public record UserUpdateDto(
        java.util.UUID id, String username,
        String password,
        String fullname
) {
}
