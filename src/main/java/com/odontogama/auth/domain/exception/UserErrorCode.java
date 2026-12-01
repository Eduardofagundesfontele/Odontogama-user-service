package com.odontogama.auth.domain.exception;

public enum UserErrorCode {

    INVALID_NAME("USER_001", "name is invalid"),
    INVALID_EMAIL("USER_002", "email is invalid"),
    USER_NOT_FOUND("USER_003", "user not found"),
    INVALID_PASSWORD("USER_004", "password is invalid"),
    EMAIL_ALREADY_EXISTS("USER_005", "email already exists"),
    INVALID_CREDENTIALS("USER_006","invalid email or password"),
    ACCESS_DENIED("USER_007","access denied"),
    USER_INACTIVE("USER_008", "user is inactive"),
    INVALID_CRO("USER_009", "cro is invalid"),
    CRO_ALREADY_EXISTS("USER_010", "cro already exists");

    private final String code;
    private final String message;

    UserErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getCode() {
        return code;
    }
}
