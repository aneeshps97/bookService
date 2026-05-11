package com.example.BookingService.exceptionhandler;

import com.example.BookingService.constants.ErrorCodes;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingServiceException extends RuntimeException  {
    ErrorCodes errorCode;
}
