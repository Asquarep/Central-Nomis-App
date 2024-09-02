package org.nomis.central.exception;


import lombok.Getter;
import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.*;


@Getter
public enum ErrorCodes {

    NO_Code(0,NOT_IMPLEMENTED,"No code"),
//    INCORRECT_PASSWORD(300,BAD_REQUEST,"Password is incorrect"),
//    UNMATCHED_PASSWORD(301,BAD_REQUEST,"new password does not match"),
    ACCOUNT_LOCKED(401,UNAUTHORIZED,"User account is locked"),
    ACCOUNT_DISABLED(401,UNAUTHORIZED,"user account is disabled"),
    BAD_CREDENTIALS(401,UNAUTHORIZED,"login/password is incorrect"),
    ;


    private final int code;
    private final String description;
    private final HttpStatus httpStatusCode;

    ErrorCodes(int code,HttpStatus httpStatusCode, String description) {
        this.code = code;
        this.description = description;
        this.httpStatusCode = httpStatusCode;
    }
}
