package com.example.BookingService.mapper;

import com.example.BookingService.dto.BookingDTO;
import com.example.BookingService.entity.Booking;
import org.springframework.stereotype.Component;

@Component
public class BookingDtoMapper {
    public static Booking mapToBooking(BookingDTO bookingDTO, Booking booking){
        booking.setUserId(bookingDTO.getUserId());
        booking.setDateOfBooking(bookingDTO.getDate());
        booking.setSlotId(bookingDTO.getSlotId());
        return booking;
    }

    public static BookingDTO mapToBookingDto(BookingDTO bookingDTO,Booking booking){
        bookingDTO.setUserId(booking.getUserId());
        bookingDTO.setDate(booking.getDateOfBooking());
        bookingDTO.setSlotId(booking.getSlotId());
        return bookingDTO;
    }
}
