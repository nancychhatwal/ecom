package com.ecommerce.sb_ecom.Exceptions;

import com.ecommerce.sb_ecom.payload.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.security.core.AuthenticationException;

import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
    Map<String,String> response = new HashMap<>();
    e.getBindingResult().getAllErrors().forEach(err->{
        String field = ((FieldError)err).getField();
        String msg = err.getDefaultMessage();
        response.put(field,msg);
    });
    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse> handleResourceNotFoundException(ResourceNotFoundException e){
       String msg = e.getMessage(); /*this getMessage we haven't created anywhere, but it has been
                                      given by RuntimeException class which is being extended by
                                      ResourceNotFoundException class*/
        APIResponse apiRes = new APIResponse();
        apiRes.setMessage(msg);
        apiRes.setStatus(false);
        return new ResponseEntity<>(apiRes,HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler(APIException.class)
    public ResponseEntity<APIResponse> handleAPIException(APIException e){
        String msg = e.getMessage(); /*this getMessage we haven't created anywhere, but it has been
                                      given by RuntimeException class which is being extended by
                                      APIException class*/
        APIResponse apiRes = new APIResponse();
        apiRes.setMessage(msg);
        apiRes.setStatus(false);
        return new ResponseEntity<>(apiRes,HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<APIResponse> handleAuthException(AuthenticationException e){
        APIResponse apiRes = new APIResponse();
        apiRes.setMessage("Bad Credentials");
        apiRes.setStatus(false);
        return new ResponseEntity<>(apiRes,HttpStatus.UNAUTHORIZED);

    }

}
