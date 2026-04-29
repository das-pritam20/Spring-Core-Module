package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbeans.GroceryStore;

public class MainApp {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		
		GroceryStore gs = ctx.getBean("gs",GroceryStore.class);

		System.out.println("-------------Store Details--------------");
		System.out.println(gs.StoreDetails());
		System.out.println("Total price after discount : " + gs.calculateDiscount(2136));
	}
}
