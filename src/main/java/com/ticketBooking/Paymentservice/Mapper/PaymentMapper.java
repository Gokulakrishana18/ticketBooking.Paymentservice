package com.ticketBooking.Paymentservice.Mapper;

import com.ticketBooking.Paymentservice.Dto.paymentDto;
import com.ticketBooking.Paymentservice.Model.Payment;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Component
public class PaymentMapper {

    private static final AtomicInteger counter = new AtomicInteger(0);

public Payment createPayment(paymentDto dto){
    Payment payment = new Payment();
    payment.setTransactionID(generatePaymentId());
    payment.setPaymentType(dto.getPaymentType());
    payment.setPaymentId(dto.getPaymentId());
    payment.setTotalAmount(dto.getTotalAmount());
    payment.setSuccess(true);
    return payment;
}

    public static synchronized String generatePaymentId() {
        long seconds = System.currentTimeMillis() / 1000;
        int count = counter.getAndIncrement() % 100; // 2 digits
        return String.valueOf(seconds).substring(0, 8) + String.format("%02d", count);
    }
}
