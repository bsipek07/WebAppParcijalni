package hr.algebra.vjezba6.security;

import jakarta.validation.constraints.NotBlank;

public record AuthRequest (
        @NotBlank String Username,
        @NotBlank String password
){}

