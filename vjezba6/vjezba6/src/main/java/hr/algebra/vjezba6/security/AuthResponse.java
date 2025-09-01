package hr.algebra.vjezba6.security;

public record AuthResponse(String token, String tokenType, long expieresInMs) {
}
