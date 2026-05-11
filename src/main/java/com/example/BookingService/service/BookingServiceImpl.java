package com.example.BookingService.service;

import com.example.BookingService.constants.ErrorCodes;
import com.example.BookingService.dto.AutoAssignDTO;
import com.example.BookingService.dto.BookingDTO;
import com.example.BookingService.entity.Booking;
import com.example.BookingService.exceptionhandler.BookingServiceException;
import com.example.BookingService.mapper.BookingDtoMapper;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import com.example.BookingService.repository.BookingRepository;

@Service
@AllArgsConstructor
public class BookingServiceImpl implements IBookingService {
    BookingRepository bookingRepository;
    Logger logger = LoggerFactory.getLogger(BookingServiceImpl.class);

    @Override
    public List<BookingDTO> getBookingByUserSpaceAndDate(int userId, String date, int spaceId) throws BookingServiceException {
        List<Booking> bookings = bookingRepository.findBySpaceIdAndUserIdAndDate(spaceId,userId,LocalDate.parse(date));
        if(bookings.isEmpty()){
            throw new BookingServiceException(ErrorCodes.UNABLE_TO_FIND_BOOKING);
        }
        List<BookingDTO> bookingDTOs = new ArrayList<>();
        for(Booking booking:bookings){
            BookingDTO bookingDTO = BookingDtoMapper.mapToBookingDto(new BookingDTO(),booking);
            bookingDTOs.add(bookingDTO);
        }
        return bookingDTOs;
    }

    @Override
    public List<BookingDTO> getFreeSlotsInSpace(int spaceId) throws BookingServiceException {
        List<Booking> bookings = bookingRepository.findBySpaceIdAndUserId(spaceId,0);
        if(bookings.isEmpty()){
            throw new BookingServiceException(ErrorCodes.UNABLE_TO_FIND_BOOKING);
        }
        List<BookingDTO> bookingDTOs = new ArrayList<>();
        for(Booking booking:bookings){
            BookingDTO bookingDTO = BookingDtoMapper.mapToBookingDto(new BookingDTO(),booking);
            bookingDTOs.add(bookingDTO);
        }
        return bookingDTOs;
    }

    @Override
    public List<BookingDTO> releaseSlot(int bookingId) throws BookingServiceException {
        List<Booking> bookings = new ArrayList<>();
        try {
            Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new BookingServiceException(ErrorCodes.UNABLE_TO_FIND_BOOKING));
            booking.setUserId(0);
            booking = bookingRepository.save(booking);
            bookings.add(booking);
        } catch (Exception e) {
            throw new BookingServiceException(ErrorCodes.UNABLE_TO_RELEASE_SLOT);
        }
        List<BookingDTO> bookingDTOs = new ArrayList<>();
        for(Booking booking:bookings){
            BookingDTO bookingDTO = BookingDtoMapper.mapToBookingDto(new BookingDTO(),booking);
            bookingDTOs.add(bookingDTO);
        }
        return bookingDTOs;
    }

    @Override
    public List<BookingDTO> bookSlotForUser(int userId, int bookingId) throws BookingServiceException {
        List<Booking> bookings = new ArrayList<>();
        try {
            Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new BookingServiceException(ErrorCodes.UNABLE_TO_FIND_BOOKING));
            booking.setUserId(userId);
            booking = bookingRepository.save(booking);
            bookings.add(booking);
        } catch (Exception e) {
            throw new BookingServiceException(ErrorCodes.UNABLE_TO_BOOK_SLOT);
        }
        List<BookingDTO> bookingDTOs = new ArrayList<>();
        for(Booking booking:bookings){
            BookingDTO bookingDTO = BookingDtoMapper.mapToBookingDto(new BookingDTO(),booking);
            bookingDTOs.add(bookingDTO);
        }
        return bookingDTOs;
    }

    @Override
    public List<BookingDTO> getBookingByUserForSpace(int userId, int spaceId) throws BookingServiceException {
        List<Booking> bookings = bookingRepository.findBySpaceIdAndUserId(spaceId,userId);
        if(bookings.isEmpty()){
            throw new BookingServiceException(ErrorCodes.UNABLE_TO_FIND_BOOKING);
        }
        List<BookingDTO> bookingDTOs = new ArrayList<>();
        for(Booking booking:bookings){
            BookingDTO bookingDTO = BookingDtoMapper.mapToBookingDto(new BookingDTO(),booking);
            bookingDTOs.add(bookingDTO);
        }
        return bookingDTOs;
    }

    @Override
    public List<BookingDTO> getBookingForSpace(int spaceId) throws BookingServiceException {
        List<Booking> bookings = bookingRepository.findBySpaceId(spaceId);
        if(bookings.isEmpty()){
            throw new BookingServiceException(ErrorCodes.UNABLE_TO_FIND_BOOKING);
        }
        List<BookingDTO> bookingDTOs = new ArrayList<>();
        for(Booking booking:bookings){
            BookingDTO bookingDTO = BookingDtoMapper.mapToBookingDto(new BookingDTO(),booking);
            bookingDTOs.add(bookingDTO);
        }
        return bookingDTOs;
    }

    @Override
    public List<BookingDTO> assignSlotToUser(BookingDTO bookingDTO) throws BookingServiceException {
        Booking booking = BookingDtoMapper.mapToBooking(bookingDTO,new Booking());
        bookingRepository.save(booking);
        List<BookingDTO> bookingDTOs= new ArrayList<>();
        bookingDTOs.add(BookingDtoMapper.mapToBookingDto(new BookingDTO(),booking));
        return bookingDTOs;
    }

    @Override
    public List<BookingDTO> removeBooking(int id) throws BookingServiceException {
        List<Booking> bookings = new ArrayList<>();
        List<BookingDTO> bookingDTOS = new ArrayList<>();
        Booking booking = bookingRepository.findById(id).orElseThrow(() -> new BookingServiceException(ErrorCodes.UNABLE_TO_FIND_BOOKING));
        bookingRepository.delete(booking);
        bookings = bookingRepository.findAll();
        for(Booking booking1:bookings){
            bookingDTOS.add(BookingDtoMapper.mapToBookingDto(new BookingDTO(),booking1));
        }
        return bookingDTOS;
    }

    @Override
    public List<BookingDTO> autoAssignSlotsToUsers(AutoAssignDTO autoAssignRequest) throws BookingServiceException {
        List<BookingDTO> bookings = new ArrayList<>();
        try {
            //before assigning delete the existing entry for the space area if any
            List<Booking> existingBookings = bookingRepository.findBySpaceId(autoAssignRequest.getSpaceId());
            for (Booking booking : existingBookings) {
                bookingRepository.deleteById(booking.getBookingId());
            }
            List<BookingDTO> bookingRequests = createRequest(autoAssignRequest);
            logger.info("Booking requests::"+bookingRequests.toString());

            for (BookingDTO bookingRequest : bookingRequests) {
                bookings.addAll(assignSlotToUser(bookingRequest));
            }
        } catch (Exception e) {
            throw new BookingServiceException(ErrorCodes.AUTO_ASSIGNING_FAILED);
        }
        return bookings;
    }

    private List<BookingDTO> createRequest(AutoAssignDTO request) {
        List<BookingDTO> assignments = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        LocalDate start = LocalDate.parse(request.getStartDate(), formatter);
        LocalDate end = LocalDate.parse(request.getEndDate(), formatter);

        //from the userList create a sublist and then assign the slots to each of the members in the list
        //repeat for each day and then increase the index for that list then the issue will be solved
        List<Integer> userList = request.getUserIds();
        List<Integer> slotIdList = request.getSlotIds();
        int frequency = request.getFrequency();
        int usersForTheDayIndex = 0;
        List<List<Integer>> listOfUsersForDay = generateBalancedSublists(userList, slotIdList.size());
        for (LocalDate date = start; !date.isAfter(end); ) {
            for (int i = 0; i < frequency &&!date.isAfter(end); i++) {
                List<Integer> subList = listOfUsersForDay.get(usersForTheDayIndex % listOfUsersForDay.size());
                for (int j=0;j<subList.size();j++) {
                    assignments.add(new BookingDTO(subList.get(j), request.getSpaceId(),date,slotIdList.get(j)));
                }
                date = date.plusDays(1);
            }
            usersForTheDayIndex++;
        }

        return assignments;
    }

    private <T> List<List<T>> generateBalancedSublists(List<T> list, int windowSize) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List must not be null or empty");
        }
        if (windowSize <= 0 || windowSize > list.size()) {
            if (windowSize > list.size()) {
                windowSize = list.size();
            } else {
                throw new IllegalArgumentException("Window size must must be grater than 0");
            }

        }

        List<List<T>> result = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            List<T> sub = new ArrayList<>();
            for (int j = 0; j < windowSize; j++) {
                sub.add(list.get((i + j) % list.size())); // wrap-around
            }
            result.add(sub);
        }

        return result;
    }
}
