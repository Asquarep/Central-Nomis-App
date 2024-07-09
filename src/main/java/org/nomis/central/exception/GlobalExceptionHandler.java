//package org.nomis.central.exception;
//
//import jakarta.mail.MessagingException;
//import jakarta.validation.ConstraintViolationException;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.security.authentication.DisabledException;
//import org.springframework.security.authentication.LockedException;
//
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//
//import java.util.HashSet;
//import java.util.Set;
//
//import static org.springframework.http.HttpStatus.*;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(LockedException.class)
//    public ResponseEntity<ExceptionResponse> handleLockedException(LockedException ex){
//        return ResponseEntity
//                .status(UNAUTHORIZED)
//                .body(ExceptionResponse.builder()
//                        .errorCode(ErrorCodes.ACCOUNT_LOCKED.getCode())
//                        .errorDescription(ErrorCodes.ACCOUNT_LOCKED.getDescription())
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//
//    @ExceptionHandler(DisabledException.class)
//    public ResponseEntity<ExceptionResponse> handleDisabledException(DisabledException ex){
//        return ResponseEntity
//                .status(UNAUTHORIZED)
//                .body(ExceptionResponse.builder()
//                        .errorCode(ErrorCodes.ACCOUNT_DISABLED.getCode())
//                        .errorDescription(ErrorCodes.ACCOUNT_DISABLED.getDescription())
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(BadCredentialsException.class)
//    public ResponseEntity<ExceptionResponse> handleBadCredentialsException(BadCredentialsException ex){
//        return ResponseEntity
//                .status(UNAUTHORIZED)
//                .body(ExceptionResponse.builder()
//                        .errorCode(ErrorCodes.BAD_CREDENTIALS.getCode())
//                        .errorDescription(ErrorCodes.BAD_CREDENTIALS.getDescription())
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(MessagingException.class)
//    public ResponseEntity<ExceptionResponse> handleMessagingException(MessagingException ex){
//        return ResponseEntity
//                .status(INTERNAL_SERVER_ERROR)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//    @ExceptionHandler(ConstraintViolationException.class)
//    public ResponseEntity<ExceptionResponse>handleConstraintException(ConstraintViolationException ex){
//        return ResponseEntity
//                .status(BAD_REQUEST)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<ExceptionResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
//        Set<String> errors = new HashSet<>();
//        ex.getBindingResult().getAllErrors().forEach(error -> {
//
//            var errorMessage = error.getDefaultMessage();
//            errors.add(errorMessage);
//                }
//        );
//        return ResponseEntity
//                .status(BAD_REQUEST)
//                .body(ExceptionResponse.builder()
//                        .validationErrors(errors)
//                        .build());
//    }
//
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ExceptionResponse> handleException(Exception ex){
//        return ResponseEntity
//                .status(INTERNAL_SERVER_ERROR)
//                .body(ExceptionResponse.builder()
//                        .errorDescription("internal error please contact the admin")
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(OrganizationNotFoundException.class)
//    public ResponseEntity<ExceptionResponse> handleOrganizationNotFoundException(OrganizationNotFoundException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//    @ExceptionHandler(OrganizationAlreadyExistException.class)
//    public ResponseEntity<ExceptionResponse> handleOrganizationAlreadyExistException(OrganizationAlreadyExistException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(PermissionAlreadyExistException.class)
//    public ResponseEntity<ExceptionResponse> handlePermissionAlreadyExistException(PermissionAlreadyExistException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(PermissionNotFoundException.class)
//    public ResponseEntity<ExceptionResponse> handlePermissionNotFoundException(PermissionNotFoundException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(RoleNotFoundException.class)
//    public ResponseEntity<ExceptionResponse> handleRoleNotFoundException(RoleNotFoundException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(RoleAlreadyExistException.class)
//    public ResponseEntity<ExceptionResponse> handleRoleAlreadyExistException(RoleAlreadyExistException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(UserNotFoundException.class)
//    public ResponseEntity<ExceptionResponse> handleUserNotFoundException(UserNotFoundException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(UserAlreadyExistException.class)
//    public ResponseEntity<ExceptionResponse> handleUserAlreadyExistException(UserAlreadyExistException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//    @ExceptionHandler(TokenHasExpiredException.class)
//    public ResponseEntity<ExceptionResponse> handleTokenHasExpiredException(TokenHasExpiredException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(TokenNotFoundException.class)
//    public ResponseEntity<ExceptionResponse> handleTokenNotFoundException(TokenNotFoundException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//    @ExceptionHandler(MailNotSentException.class)
//    public ResponseEntity<ExceptionResponse> handleMailNotSentException(MailNotSentException ex){
//        return ResponseEntity
//                .status(NOT_FOUND)
//                .body(ExceptionResponse.builder()
//                        .error(ex.getMessage())
//                        .build());
//    }
//
//
//
//
//}
