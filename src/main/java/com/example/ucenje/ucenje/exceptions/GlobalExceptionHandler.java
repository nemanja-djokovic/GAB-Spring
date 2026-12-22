package com.example.ucenje.ucenje.exceptions;

import com.example.ucenje.ucenje.DTO.HTTPResponse.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

// Govori springu da je ovo globalni exception handler i kako da mapira odgovore.
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundExceptions.class)
    public ResponseEntity<ApiResponse<String>> handleNotFound(NotFoundExceptions ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.bad(ex.getMessage()));
    }


    //HANDLER DTO ERRORS -> @Valid
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleArgumentException(MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.status(400).body(ApiResponse.bad(errors));
    }

    // JSON nije parsable
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<String>> handleUnparsableInput(HttpMessageNotReadableException ex){
        return ResponseEntity.status(400).body(ApiResponse.bad("Input is not parsable"));
    }


    //Baca se automatski od springa ako se ne ne moze parsirati parametar iz url aa u odgovarajuci tip
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<String>> handleParameterMismatch(MethodArgumentTypeMismatchException ex){
        return ResponseEntity.status(400).body(ApiResponse.bad("Route is not executable"));
    }


    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiResponse<String>> conflictExceptionHandler(Exception ex){
        return ResponseEntity.status(409).body(ApiResponse.bad(ex.getMessage())); //409 konflikt

    }




    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> generalPurposeExceptionHandler(Exception ex){
        return ResponseEntity.status(500).body(ApiResponse.bad("Unknown error occured"));

    }






}
