package com.ticketBooking.Paymentservice.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class paymentDto {

    private Long userID;
    private Long movieID;
    private String paymentType;
    private String paymentId;
    private double TotalAmount;
}
