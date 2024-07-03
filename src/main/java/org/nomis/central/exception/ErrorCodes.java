package org.nomis.central.exception;


import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.*;


public enum ErrorCodes {

    NO_Code(0,NOT_IMPLEMENTED,"No code"),
    INCORRECT_PASSWORD(300,BAD_REQUEST,"Password is incorrect"),
    UNMATCHED_PASSWORD(301,BAD_REQUEST,"new password does not match"),
    ACCOUNT_LOCKED(302,FORBIDDEN,"User account is locked"),
    ACCOUNT_DISABLED(301,FORBIDDEN,"user account is disable"),
    BAD_CREDENTIALS(301,FORBIDDEN,"login/password is incorrect"),
    ;


    @Getter
    private final int code;
    @Getter
    private final String description;
    @Getter
    private final HttpStatus httpStatusCode;

    ErrorCodes(int code,HttpStatus httpStatusCode, String description) {
        this.code = code;
        this.description = description;
        this.httpStatusCode = httpStatusCode;
    }
}
