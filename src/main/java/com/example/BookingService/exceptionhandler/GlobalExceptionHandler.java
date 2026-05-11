package com.example.BookingService.exceptionhandler;
import com.example.BookingService.constants.ErrorCodes;
import com.example.BookingService.dto.Response;
import jakarta.validation.ConstraintViolationException;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.ConstraintViolation;


@AllArgsConstructor
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    public static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
   @ExceptionHandler(BookingServiceException.class)
    public <T> ResponseEntity<Response<T>> handleException(BookingServiceException e){
        Response<T> response = new Response<>();
        response.setStatus(e.getErrorCode().getCode());
        response.setMessage(e.getErrorCode().getMessage());
        return new ResponseEntity<Response<T>>(response, HttpStatus.OK);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            @NotNull MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Map<String,String> validationErrors = new HashMap<>();
        List<ObjectError> validationErrorList = ex.getBindingResult().getAllErrors();
        validationErrorList.forEach((error)->{
            String fieldName = ((FieldError)error).getField();
            String validationMsg = error.getDefaultMessage();
            validationErrors.put(fieldName,validationMsg);
        });
        return new ResponseEntity<>(validationErrors,HttpStatus.BAD_REQUEST);
    }



   @ExceptionHandler(Exception.class)
    public <T> ResponseEntity<Response<T>> handleGeneralException(Exception e) {
       logger.error("Unhandled exception: {}", e.getMessage(), e);
       Response<T> response = new Response<>();
       String message = ErrorCodes.GENERAL_EXCEPTION.getMessage();

       // Check if it's a parameter validation error
       if (e instanceof ConstraintViolationException cvEx) {
           // Extract only the messages, joining them if there are multiple
           message = cvEx.getConstraintViolations().stream()
                   .map(ConstraintViolation::getMessage)
                   .collect(Collectors.joining(", "));
           response.setStatus(ErrorCodes.VALIDATION_FAILED.getCode()); // Or use your specific code
       } else {
           response.setStatus(ErrorCodes.GENERAL_EXCEPTION.getCode());
       }
       response.setMessage(message);
       return new ResponseEntity<Response<T>>(response, HttpStatus.BAD_REQUEST);
   }
}
