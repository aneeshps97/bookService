package com.example.BookingService.constants;
import lombok.Getter;
import org.springframework.http.HttpStatus;
@Getter
public enum ErrorCodes {
    SUCCESSFULLY_AUTO_ASSIGNED_SLOTS_TO_USERS(98,"AssignmentSuccess",HttpStatus.OK),
    SUCCESSFULLY_ASSIGNED_SLOT_TO_USER(99, "Success", HttpStatus.OK),
    FOUND_BOOKING(100, "Success", HttpStatus.OK),
    FOUND_FREE_SLOT(102,"found free slot" , HttpStatus.OK),
    BOOKED_FREE_SLOT(103,"booked free slot",HttpStatus.ACCEPTED),
    SUCCESSFULLY_RELEASED_ASSIGNED_SLOTS(104,"Released",HttpStatus.ACCEPTED),
    REMOVED_BOOKING(114, "Removed", HttpStatus.ACCEPTED),
    UNABLE_TO_FIND_BOOKING(115,"Booking not found",HttpStatus.OK),
    UNABLE_TO_RELEASE_SLOT(116,"Unable to release",HttpStatus.OK),
    UNABLE_TO_BOOK_SLOT(117,"Unable to reassign",HttpStatus.OK),
    AUTO_ASSIGNING_FAILED(118,"failed",HttpStatus.OK);


    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    ErrorCodes(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }
}