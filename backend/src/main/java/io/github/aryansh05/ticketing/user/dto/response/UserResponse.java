package io.github.aryansh05.ticketing.user.dto.response;

import io.github.aryansh05.ticketing.user.domain.entity.AuthProvider;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String fullName,
        String email,
        AuthProvider authProvider
) {
}
