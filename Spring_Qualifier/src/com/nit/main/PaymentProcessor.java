package com.nit.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.nit.sbeans.PaymentService;

@Component("pp")
public class PaymentProcessor {
	
	PaymentService paymentService;
	
	
	@Autowired
	@Qualifier("gpay")
	public  void setPaymentService(PaymentService paymentService) {
		this.paymentService = paymentService;
	}



	public  void processPayment(double amount) {
		paymentService.pay(amount);
	}
}
