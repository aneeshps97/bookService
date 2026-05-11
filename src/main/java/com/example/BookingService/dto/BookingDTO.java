package com.example.BookingService.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class BookingDTO {
    int userId;
    int spaceId;
    private LocalDate date;
    int slotId;
}
