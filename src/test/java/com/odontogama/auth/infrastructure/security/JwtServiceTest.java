package com.odontogama.auth.infrastructure.security;

import com.odontogama.auth.domain.model.User;
import com.odontogama.auth.domain.model.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        ReflectionTestUtils.setField(jwtService,"secret", "dGVzdC1zZWNyZXQta2V5LWZvci1qd3QtdGVzdHMtMTIzNDU2");

        ReflectionTestUtils.setField(jwtService, "expiration", 3600000L);
    }

    @Test
    @DisplayName("should generate token with id, email and role")
    void shouldGenerateTokenWithIdEmailAndRole() {
        // Arrange
        User user = User.reconstruct(4L,
                "a@a.com",
                "luiz",
                "1254",
                "senha123",
                UserRole.PROFESSIONAL,
                true,
                LocalDateTime.now(),
                LocalDateTime.now());

        // Act
        String token = jwtService.generateToken(user);

        // Assert
        assertEquals(user.getId(),jwtService.extractId(token));
        assertEquals(user.getRole().name(),jwtService.extractRole(token));
        assertEquals(user.getEmail(),jwtService.extractEmail(token));
    }
}
