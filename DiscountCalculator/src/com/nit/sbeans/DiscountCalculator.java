package com.nit.sbeans;

import java.time.LocalDate;

public class DiscountCalculator {
	Product product;
	LocalDate ldate;
	
	public void setProduct(Product product) {
		this.product = product;
	}
	public void setLdate(LocalDate ldate) {
		this.ldate = ldate;
	}
	
	public void calculateDiscount() {
		if(ldate.getDayOfWeek().getValue()>5) {
			System.out.println("Discount of 10% Applied due to weekend.");
			System.out.println("Final price after discount :" + (product.price - (product.price*0.1)));
		}
		else {
			System.out.println("No discounts on weekdays.");
			System.out.println("Final price :" + product.price);
		}
	}
}
