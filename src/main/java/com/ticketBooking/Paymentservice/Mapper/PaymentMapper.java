package com.ticketBooking.Paymentservice.Mapper;

import com.ticketBooking.Paymentservice.Dto.paymentDto;
import com.ticketBooking.Paymentservice.Model.Enum.PaymentStatus;
import com.ticketBooking.Paymentservice.Model.Payment;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class PaymentMapper {

    private static final AtomicInteger counter = new AtomicInteger(0);

public Payment createPayment(paymentDto dto){
    Payment payment = new Payment();
    payment.setCreatedAt(LocalDateTime.now());
    payment.setUserId(dto.getUserId());
    payment.setCurrency("IND");
    payment.setPaymentIntentId(getPaymentIntentId(dto.getBookingId()));
    payment.setGatewayTransactionId(generatePaymentId());
    payment.setAmount(dto.getAmount());
    payment.setBookingId(dto.getBookingId());
    payment.setStatus(PaymentStatus.SUCCESS);
    return payment;
}

    public static synchronized String generatePaymentId() {
        long seconds = System.currentTimeMillis() / 1000;
        int count = counter.getAndIncrement() % 100; // 2 digits
        return String.valueOf(seconds).substring(0, 8) + String.format("%02d", count);
    }

    public static synchronized String getPaymentIntentId(String bookingId){
    Long seconds = System.currentTimeMillis()/1000;
    String paymentId = "PAY"+ String.valueOf(seconds)+ bookingId.substring(0,5);
    return  paymentId;

    }
}
