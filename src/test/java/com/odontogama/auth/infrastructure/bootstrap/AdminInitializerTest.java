package com.odontogama.auth.infrastructure.bootstrap;

import com.odontogama.auth.application.usecase.CreateUserUseCase;
import com.odontogama.auth.domain.model.UserRole;
import com.odontogama.auth.domain.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminInitializerTest {
     @Mock
    private CreateUserUseCase createUserUseCase;
     @Mock
    private UserRepository userRepository;

    private AdminInitializer adminInitializer;

    @BeforeEach
    void setUp() {
        adminInitializer = new AdminInitializer(
                createUserUseCase, userRepository,
                "admin@odontogama.com", "paula",
                "senha12345");
    }

    @Test
    @DisplayName("should create admin when not exists")
    void shouldCreateAdminWhenNotExists() throws Exception{
        //Arrange
        when(userRepository.existsByEmail("admin@odontogama.com")).thenReturn(false);

        //Act
        adminInitializer.run(null);

        //Assert
        verify(createUserUseCase).execute("admin@odontogama.com","paula",
                null,"senha12345", UserRole.ADMIN);
    }

    @Test
    @DisplayName("should not create admin when already exists")
    void shouldNotCreateAdminWhenAlreadyExists() throws Exception{
        //Arrange
        when(userRepository.existsByEmail("admin@odontogama.com")).thenReturn(true);

        //Act
        adminInitializer.run(null);

        //Assert
        verify(createUserUseCase,never()).execute(any(),any(),any(),any(),any());
    }
}
