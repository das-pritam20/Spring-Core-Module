package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("gpay")
//@Primary
public class GpayPaymentService implements PaymentService {
	@Override
	public void pay(double amount) {
		System.out.println("Paid using Gpay");
	}
}
