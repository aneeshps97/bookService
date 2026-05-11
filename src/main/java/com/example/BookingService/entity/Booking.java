package com.example.BookingService.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Getter
@Setter
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;
    private int userId;
    private int SlotId;
    private int SpaceId;
    private LocalDate dateOfBooking;
    //if we give this updatable = false this column will not get used the update  query
    @CreatedBy
    @Column(updatable = false)
    private String cratedBy;
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedBy
    @Column(insertable = false)
    private String updatedBy;
    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime updatedAt;


}
