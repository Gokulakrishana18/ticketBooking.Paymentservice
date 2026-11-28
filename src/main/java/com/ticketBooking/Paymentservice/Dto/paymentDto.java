package com.ticketBooking.Paymentservice.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class paymentDto {

    private String bookingId;
    private Long userId;
    private Double amount;
    private String currency;
    private String paymentMethod;
}
