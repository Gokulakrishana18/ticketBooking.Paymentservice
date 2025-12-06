package com.ticketBooking.Paymentservice.Controller;


import com.ticketBooking.Paymentservice.Dto.paymentDto;
import com.ticketBooking.Paymentservice.Service.paymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final paymentService paymentService;

    public PaymentController(paymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<String> createPayment(@RequestBody  paymentDto dto){
        String paymentId =  paymentService.payment(dto);
        return new ResponseEntity<>(paymentId, HttpStatus.CREATED);
    }
}
