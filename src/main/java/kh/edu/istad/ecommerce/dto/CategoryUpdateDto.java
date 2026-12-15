package kh.edu.istad.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryUpdateDto(
        @NotBlank
        @Size(min = 2, max = 50)
        String name,

        @NotBlank
        @Size(max = 255)
        String icon
) {
}