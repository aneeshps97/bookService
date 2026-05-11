package com.example.BookingService.service;

import com.example.BookingService.dto.AutoAssignDTO;
import com.example.BookingService.dto.BookingDTO;
import org.springframework.stereotype.Service;
import com.example.BookingService.exceptionhandler.BookingServiceException;

import java.util.List;

@Service
public interface IBookingService {
    List<BookingDTO> getBookingByUserSpaceAndDate(int userId, String date, int spaceId) throws Exception;
    List<BookingDTO> getFreeSlotsInSpace(int spaceId) throws BookingServiceException;
    List<BookingDTO> releaseSlot(int bookingId) throws BookingServiceException;
    List<BookingDTO> bookSlotForUser(int userId, int bookingId) throws BookingServiceException;
    List<BookingDTO> getBookingByUserForSpace(int userId,int spaceId) throws BookingServiceException;
    List<BookingDTO> getBookingForSpace(int spaceId) throws BookingServiceException;
    List<BookingDTO> assignSlotToUser(BookingDTO bookingDTO) throws BookingServiceException;
    List<BookingDTO> removeBooking(int id) throws BookingServiceException;
    List<BookingDTO> autoAssignSlotsToUsers(AutoAssignDTO autoAssignDTO) throws BookingServiceException;
}
