package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(com.nit.config.AppConfig.class);
		PaymentProcessor pp = ctx.getBean(PaymentProcessor.class);
		pp.processPayment(200);
		
	}

}
