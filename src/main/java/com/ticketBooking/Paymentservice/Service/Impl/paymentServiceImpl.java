package com.ticketBooking.Paymentservice.Service.Impl;

import com.ticketBooking.Paymentservice.Dto.paymentDto;
import com.ticketBooking.Paymentservice.Mapper.PaymentMapper;
import com.ticketBooking.Paymentservice.Model.Payment;
import com.ticketBooking.Paymentservice.Repo.PaymentRepo;
import com.ticketBooking.Paymentservice.Service.paymentService;
import org.springframework.stereotype.Service;

@Service
public class paymentServiceImpl implements paymentService {

    public final PaymentMapper paymentMapper;

    public final PaymentRepo paymentRepo;

    public paymentServiceImpl (PaymentMapper paymentMapper,PaymentRepo paymentRepo){
        this.paymentMapper = paymentMapper;
        this.paymentRepo = paymentRepo;
    }

    @Override
    public String payment(paymentDto paymentDto) {
        Payment payment = paymentMapper.createPayment(paymentDto);
        paymentRepo.save(payment);
        return payment.getTransactionID();
    }
}
