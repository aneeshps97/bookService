package com.example.BookingService.repository;

import com.example.BookingService.dto.BookingDTO;
import com.example.BookingService.entity.Booking;
import com.example.BookingService.exceptionhandler.BookingServiceException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
  List<Booking> findBySpaceId(int spaceId) throws BookingServiceException;
  List<Booking> findBySpaceIdAndUserId(int spaceId, int userId) throws BookingServiceException;
  List<Booking> findBySpaceIdAndUserIdAndDate(int spaceId, int userId, LocalDate date) throws BookingServiceException;

}
