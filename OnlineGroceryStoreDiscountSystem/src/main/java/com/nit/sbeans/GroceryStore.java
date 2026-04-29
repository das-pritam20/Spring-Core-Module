package com.nit.sbeans;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;

@Component("gs")
//@Scope("prototype")
public class GroceryStore {
	
	@Value("${storeId}")
	private int storeId;
	@Value("${storeName}")
	private String storeName;
	@Value("${location}")
	private String location;
	@Value("${discountPercentage}")
	private double discountPercentage;
	@Value("${homeDeliveryAvailable}")
	private boolean homeDeliveryAvailable;
	
	public String StoreDetails() {
		return "storeId = " + storeId + "\nstoreName = " + storeName + "\nlocation = " + location
				+ "\ndiscountPercentage = " + discountPercentage + "\nhomeDeliveryAvailable = " + homeDeliveryAvailable
				+ "\n";
	}
	
	public double calculateDiscount(double amount) {
		return amount - (amount*discountPercentage/100.0);
	}
}
