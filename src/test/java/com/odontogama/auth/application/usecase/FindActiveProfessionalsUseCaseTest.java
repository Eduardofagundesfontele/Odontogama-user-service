package com.odontogama.auth.application.usecase;

import com.odontogama.auth.domain.model.User;
import com.odontogama.auth.domain.model.UserRole;
import com.odontogama.auth.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FindActiveProfessionalsUseCaseTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private FindActiveProfessionalsUseCase findActiveProfessionalsUseCase;



    @Test
    void shouldReturnActiveProfessionals(){
        //Arrange
        User user = User.create(
                "paula@gmail.com",
                "paula",
                "4567",
                "123456789",
                UserRole.PROFESSIONAL
        );
        when(userRepository.findActiveProfessionals()).thenReturn(List.of(user));

        //Act
        List<User> result = findActiveProfessionalsUseCase.execute();

        //Assert
        assertEquals(List.of(user), result);
       verify(userRepository).findActiveProfessionals();

    }

    @Test
    void shouldReturnEmptyListWhenNoProfessionalsExist(){
        //Arrange
        User user = User.create(
                "paula@gmail.com",
                "paula",
                "4567",
                "123456789",
                UserRole.PROFESSIONAL
        );
        when(userRepository.findActiveProfessionals()).thenReturn(List.of());

        //Act
        List<User> result = findActiveProfessionalsUseCase.execute();

        //Assert
        assertTrue(result.isEmpty());
        verify(userRepository).findActiveProfessionals();
    }
}
