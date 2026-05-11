package com.example.BookingService.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
public class AutoAssignDTO {
    int spaceId;
    List<Integer> UserIds;
    List<Integer> SlotIds;
    String startDate;
    String endDate;
    int frequency;
    @Override
    public String toString() {
        return "AutoAssignDTO{" +
                "spaceId=" + spaceId +
                ", UserIds=" + UserIds +
                ", SlotIds=" + SlotIds +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", frequency=" + frequency +
                '}';
    }

}
