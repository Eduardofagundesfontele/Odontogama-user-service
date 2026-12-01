package com.odontogama.auth.domain.model;

import com.odontogama.auth.domain.exception.UserErrorCode;
import com.odontogama.auth.domain.exception.UserException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    @DisplayName("should throw INVALID_CRO when professional has no cro")
    void shouldThrowWhenProfessionalHasNoCro(){
        UserException exception = assertThrows(UserException.class ,() -> User.create("a@a.com", "paula", null, "Senha123!", UserRole.PROFESSIONAL));

        assertEquals(UserErrorCode.INVALID_CRO, exception.getErrorCode());
    }

    @Test
    @DisplayName("should throw INVALID_NAME when professional has no name")
    void shouldThrowWhenProfessionalHasNoName(){


        UserException exception = assertThrows(UserException.class ,() -> User.create("a@a.com", null, "123456", "Senha123!", UserRole.PROFESSIONAL));

       assertEquals(UserErrorCode.INVALID_NAME,exception.getErrorCode());
    }

    @Test
    @DisplayName("should create admin without cro")
    void shouldCreateAdminWithoutCro() {

       User user = assertDoesNotThrow(() ->User.create("a@a.com", "pedro", null, "Senha123!", UserRole.ADMIN));

        assertEquals(UserRole.ADMIN,user.getRole());
        assertNull(user.getCro());

    }

}
