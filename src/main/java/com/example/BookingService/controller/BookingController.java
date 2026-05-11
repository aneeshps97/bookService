package com.example.BookingService.controller;

import com.example.BookingService.constants.ErrorCodes;
import com.example.BookingService.dto.AutoAssignDTO;
import com.example.BookingService.dto.BookingDTO;
import com.example.BookingService.dto.Response;
import com.example.BookingService.service.IBookingService;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.example.BookingService.response.GenerateResponse;

@RestController
@AllArgsConstructor
public class BookingController {
    static final Logger logger = LoggerFactory.getLogger(BookingController.class);
    IBookingService bookingService;
    GenerateResponse generateResponse;

    @PostMapping("booking/autoAssignSlotsToUser")
    public ResponseEntity<Response<List<BookingDTO>>>autoAssignSlotsToUsers(@RequestBody AutoAssignDTO autoAssignRequest) throws Exception{
        logger.info("Automatically assigning slots for users::{}",autoAssignRequest.toString()
        );
        List<BookingDTO> bookings = bookingService.autoAssignSlotsToUsers(autoAssignRequest);
        return generateResponse.formatResponse(ErrorCodes.SUCCESSFULLY_AUTO_ASSIGNED_SLOTS_TO_USERS,bookings);
    }

    @PostMapping("booking/assignSlotsToUser")
    public ResponseEntity<Response<List<BookingDTO>>> assignSlotsToUser(@RequestBody BookingDTO bookingRequest
    ) throws Exception {
        logger.info("assigning slots to user ::{}", bookingRequest.toString());
        List<BookingDTO> bookings = bookingService.assignSlotToUser(bookingRequest);
        return generateResponse.formatResponse(ErrorCodes.SUCCESSFULLY_ASSIGNED_SLOT_TO_USER, bookings);
    }


    @GetMapping("booking/by-date")
    public ResponseEntity<Response<List<BookingDTO>>> getBookingByUserParkingAndDate(
            @RequestParam int userId,
            @RequestParam String date,
            @RequestParam int spaceId
    ) throws Exception {
        List<BookingDTO> bookings = bookingService.getBookingByUserSpaceAndDate(userId, date, spaceId);
        return generateResponse.formatResponse(ErrorCodes.FOUND_BOOKING, bookings);
    }

    @GetMapping("booking/by-user")
    public ResponseEntity<Response<List<BookingDTO>>> getBookingByUserForParkingArea(
            @RequestParam int userId,
            @RequestParam int spaceId
    ) throws Exception {
        List<BookingDTO> bookings = null;
        bookings = bookingService.getBookingByUserForSpace(userId, spaceId);
        return generateResponse.formatResponse(ErrorCodes.FOUND_BOOKING,bookings);
    }

    @GetMapping("booking/parkingArea")
    public ResponseEntity<Response<List<BookingDTO>>> getBookingForParkingArea(
            @RequestParam int spaceId
    ) throws Exception {
        List<BookingDTO> bookings = null;
        bookings = bookingService.getBookingForSpace(spaceId);
        return generateResponse.formatResponse(ErrorCodes.FOUND_BOOKING,bookings);
    }

    @GetMapping("/booking/getFreeSlots")
    public ResponseEntity<Response<List<BookingDTO>>> getFreeSlotsInParkingArea(
            @RequestParam int spaceId
    ) throws Exception {
        List<BookingDTO> bookings = null;
        bookings = bookingService.getFreeSlotsInSpace(spaceId);
        return generateResponse.formatResponse(ErrorCodes.FOUND_FREE_SLOT,bookings);
    }

    @PutMapping("/booking/bookSlotForUser")
    public ResponseEntity<Response<List<BookingDTO>>> bookSlotForUser(
            @RequestParam int userId,
            @RequestParam int bookingId
    ) throws Exception {
        List<BookingDTO> bookings = null;
        bookings = bookingService.bookSlotForUser(userId, bookingId);
        return generateResponse.formatResponse(ErrorCodes.BOOKED_FREE_SLOT,bookings);

    }

    @PutMapping("booking/release")
    public ResponseEntity<Response<List<BookingDTO>>> releaseSlot(
            @RequestParam int bookingId
    ) throws Exception {
        logger.info("releasing the booking ::{}", bookingId);
        List<BookingDTO> bookings = bookingService.releaseSlot(bookingId);
        return generateResponse.formatResponse(ErrorCodes.SUCCESSFULLY_RELEASED_ASSIGNED_SLOTS,bookings);
    }

    @DeleteMapping("/booking/removeBooking")
    public ResponseEntity<Response<List<BookingDTO>>> removeBooking(
            @RequestParam int bookingId
    ) throws Exception {
        logger.info("Request received for deleting booking with id ::{}",bookingId
        );
        List<BookingDTO> bookings = null;
        bookings = bookingService.removeBooking(bookingId);
        return generateResponse.formatResponse(ErrorCodes.REMOVED_BOOKING, bookings);

    }


}
