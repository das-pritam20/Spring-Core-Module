package com.nit.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nit.sbeans.DiscountCalculator;

public class MainApp {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nit/appConfig/AppConfig.xml");
		
		DiscountCalculator dc = (DiscountCalculator) ctx.getBean("dc");
		dc.calculateDiscount();
	}
}
