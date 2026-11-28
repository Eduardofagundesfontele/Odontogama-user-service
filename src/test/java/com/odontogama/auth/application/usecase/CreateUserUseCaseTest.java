package com.odontogama.auth.application.usecase;

import com.odontogama.auth.domain.exception.UserErrorCode;
import com.odontogama.auth.domain.exception.UserException;
import com.odontogama.auth.domain.model.User;
import com.odontogama.auth.domain.model.UserRole;
import com.odontogama.auth.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;



@ExtendWith(MockitoExtension.class)
class CreateUserUseCaseTest {

	@Mock
	private UserRepository userRepository;

	@Mock
	private PasswordEncoder passwordEncoder;

	@InjectMocks
	private CreateUserUseCase createUserUseCase;

	@Captor
	private ArgumentCaptor<User> userCaptor;


	@Test
	void shouldEncodePasswordBeforeSaving(){
		//arrange
		String email = "eduardo@email.com";
		String password = "Senha123!";

		when(userRepository.existsByEmail(email)).thenReturn(false);

		when(passwordEncoder.encode(password)).thenReturn("encoded-password");

		//act
		createUserUseCase.execute(email, password,UserRole.PROFESSIONAL);

		//assert
		verify(userRepository).save(userCaptor.capture());

		User savedUser = userCaptor.getValue();

		assertEquals("encoded-password", savedUser.getPassword());


	}


	@Test
	void shouldThrowExceptionWhenEmailAlreadyExists() {
       // Arrange
		String email = "eduardo@email.com";
		String password = "Senha123!";

		when(userRepository.existsByEmail(email))
				.thenReturn(true);

		// Act
		UserException exception = assertThrows(
				UserException.class,
				() -> createUserUseCase.execute(email, password,UserRole.PROFESSIONAL)
		);

		// Assert
		assertEquals(UserErrorCode.EMAIL_ALREADY_EXISTS,exception.getErrorCode());

		verify(userRepository).existsByEmail(email);
		verify(userRepository, never()).save(any());
		verify(passwordEncoder,never()).encode(any());

	}

	@Test
	void shouldCreateUserWhenEmailDoesNotExist(){
		// Arrange
		String email = "eduardo@email.com";
		String password = "Senha123!";


		when(userRepository.existsByEmail(email))
				.thenReturn(false);

		when(passwordEncoder.encode(password)).thenReturn("encoded-password");

		// Act
		createUserUseCase.execute(email, password,UserRole.PROFESSIONAL);


		// Assert
		verify(userRepository).save(userCaptor.capture());

		User savedUser = userCaptor.getValue();

		assertEquals(email,savedUser.getEmail());
	}

	@Test
	void shouldSaveUserWithGivenRole(){
		// Arrange
		String email = "eduardo@email.com";
		String password = "Senha123!";

		when(userRepository.existsByEmail(email))
				.thenReturn(false);

		when(passwordEncoder.encode(password)).thenReturn("encoded-password");

		// Act
		createUserUseCase.execute(email, password,UserRole.PROFESSIONAL);

		// Assert
		verify(userRepository).save(userCaptor.capture());

		User savedUser = userCaptor.getValue();

		assertEquals(UserRole.PROFESSIONAL, savedUser.getRole());
	}





}
