package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("pytm")
public class PaytmPaymentService implements PaymentService {
	@Override
	public void pay(double amount) {
		System.out.println("Paid using Paytm");
	}
}
