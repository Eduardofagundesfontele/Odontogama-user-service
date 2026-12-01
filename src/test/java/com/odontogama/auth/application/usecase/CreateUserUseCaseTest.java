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
	private static final String EMAIL = "eduardo@email.com";
	private static final String PASSWORD = "Senha123!";
	private static final String NAME = "eduardo";
	private static final String CRO = "123456";


	@Test
	void shouldEncodePasswordBeforeSaving(){
		//arrange
		when(userRepository.existsByEmail(EMAIL)).thenReturn(false);

		when(passwordEncoder.encode(PASSWORD)).thenReturn("encoded-password");

		//act
		createUserUseCase.execute(EMAIL,NAME,CRO, PASSWORD,UserRole.PROFESSIONAL);

		//assert
		verify(userRepository).save(userCaptor.capture());

		User savedUser = userCaptor.getValue();

		assertEquals("encoded-password", savedUser.getPassword());


	}


	@Test
	void shouldThrowExceptionWhenEmailAlreadyExists() {
       // Arrange
		when(userRepository.existsByEmail(EMAIL))
				.thenReturn(true);

		// Act
		UserException exception = assertThrows(
				UserException.class,
				() ->    createUserUseCase.execute(EMAIL, NAME, CRO, PASSWORD, UserRole.PROFESSIONAL));

		// Assert
		assertEquals(UserErrorCode.EMAIL_ALREADY_EXISTS,exception.getErrorCode());

		verify(userRepository).existsByEmail(EMAIL);
		verify(userRepository, never()).save(any());
		verify(passwordEncoder,never()).encode(any());

	}

	@Test
	void shouldThrowExceptionWhenCroAlreadyExists() {
		// Arrange
		when(userRepository.existsByCro(CRO))
				.thenReturn(true);

		// Act
		UserException exception = assertThrows(
				UserException.class,
				() ->    createUserUseCase.execute(EMAIL, NAME, CRO, PASSWORD, UserRole.PROFESSIONAL));

		// Assert
		assertEquals(UserErrorCode.CRO_ALREADY_EXISTS,exception.getErrorCode());

		verify(userRepository).existsByCro(CRO);
		verify(userRepository, never()).save(any());
		verify(passwordEncoder,never()).encode(any());

	}

	@Test
	void shouldNotCheckCroWhenAdminHasNoCro(){
		// Arrange
		when(passwordEncoder.encode("Senha123!")).thenReturn("encoded-password");

		// Act
		createUserUseCase.execute("a@a.com", "pedro", null, "Senha123!", UserRole.ADMIN);

		// Assert
		verify(userRepository, never()).existsByCro(any());
	}


	@Test
	void shouldCreateUserWhenEmailDoesNotExist(){

		when(userRepository.existsByEmail(EMAIL))
				.thenReturn(false);

		when(passwordEncoder.encode(PASSWORD)).thenReturn("encoded-password");

		// Act
		createUserUseCase.execute(EMAIL, NAME, CRO, PASSWORD, UserRole.PROFESSIONAL);



		// Assert
		verify(userRepository).save(userCaptor.capture());

		User savedUser = userCaptor.getValue();

		assertEquals(EMAIL,savedUser.getEmail());
	}

	@Test
	void shouldSaveUserWithGivenRole(){
		// Arrange
		when(userRepository.existsByEmail(EMAIL))
				.thenReturn(false);

		when(passwordEncoder.encode(PASSWORD)).thenReturn("encoded-password");

		// Act
		createUserUseCase.execute(EMAIL, NAME, CRO, PASSWORD, UserRole.PROFESSIONAL);


		// Assert
		verify(userRepository).save(userCaptor.capture());

		User savedUser = userCaptor.getValue();

		assertEquals(UserRole.PROFESSIONAL, savedUser.getRole());
	}





}
