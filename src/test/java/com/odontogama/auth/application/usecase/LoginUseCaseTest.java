package com.odontogama.auth.application.usecase;

import com.odontogama.auth.domain.exception.UserErrorCode;
import com.odontogama.auth.domain.exception.UserException;
import com.odontogama.auth.domain.model.User;
import com.odontogama.auth.domain.model.UserRole;
import com.odontogama.auth.domain.repository.UserRepository;
import com.odontogama.auth.infrastructure.security.JwtService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoginUseCaseTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private LoginUseCase loginUseCase;

    private User inactiveUser() {
        return User.reconstruct(
                1L,
                "dentista@email.com",
                "Dra. Ana",
                "CRO-SP 12345",
                "encoded-password",
                UserRole.PROFESSIONAL,
                false,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }
    private User activeUser() {
        return User.reconstruct(
                1L,
                "dentista@email.com",
                "Dra. Ana",
                "CRO-SP 12345",
                "encoded-password",
                UserRole.PROFESSIONAL,
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }
    @Test
    @DisplayName("should throw when user is inactive")
    void shouldThrowWhenUserIsInactive() throws Exception{
        //Arrange
        when(userRepository.findByEmail("testemail@gmail.com")).thenReturn(Optional.of(inactiveUser()));
        when(passwordEncoder.matches("senha123","encoded-password")).thenReturn(true);

        //Act
        UserException exception = assertThrows(UserException.class,()->loginUseCase.execute("testemail@gmail.com", "senha123"));

        //Assert
        assertEquals(UserErrorCode.USER_INACTIVE,exception.getErrorCode());
        verify(jwtService,never()).generateToken(any());
    }

    @Test
    @DisplayName("should return token when credentials are valid")
    void shouldReturnTokenWhenCredentialsAreValid() throws Exception{
        //Arrange
        when(userRepository.findByEmail("testemail@gmail.com")).thenReturn(Optional.of(activeUser()));
        when(passwordEncoder.matches("senha123","encoded-password")).thenReturn(true);
        when(jwtService.generateToken(any())).thenReturn("fake-token");

        //Act
        String token = loginUseCase.execute("testemail@gmail.com","senha123");

        //Assert
        assertEquals("fake-token",token);
    }

    @Test
    @DisplayName("should throw when email not found")
    void shouldThrowWhenEmailNotFound() throws  Exception{
       //Arrange
        when(userRepository.findByEmail("naoexiste@gmail.com")).thenReturn(Optional.empty());

        //Act
        UserException exception = assertThrows(UserException.class,()->loginUseCase.execute("naoexiste@gmail.com", "senha123"));

        //Assert
        assertEquals(UserErrorCode.INVALID_CREDENTIALS,exception.getErrorCode());
        verify(passwordEncoder,never()).matches(any(),any());
        verify(jwtService,never()).generateToken(any());
    }

    @Test
    @DisplayName("should throw when password is wrong")
    void shouldThrowWhenPasswordIsWrong() throws Exception{
        //Arrange
        when(userRepository.findByEmail("testemail@gmail.com")).thenReturn(Optional.of(activeUser()));
        when(passwordEncoder.matches("senhaErrada", "encoded-password")).thenReturn(false);

        //Act
        UserException exception = assertThrows(UserException.class,()->loginUseCase.execute("testemail@gmail.com", "senhaErrada"));

        //Assert
        assertEquals(UserErrorCode.INVALID_CREDENTIALS,exception.getErrorCode());
        verify(jwtService,never()).generateToken(any());
    }
}
