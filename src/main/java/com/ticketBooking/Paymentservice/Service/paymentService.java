package com.ticketBooking.Paymentservice.Service;

import com.ticketBooking.Paymentservice.Dto.paymentDto;
import org.springframework.stereotype.Service;

@Service
public interface paymentService {

    public String payment(paymentDto paymentDto);
}
