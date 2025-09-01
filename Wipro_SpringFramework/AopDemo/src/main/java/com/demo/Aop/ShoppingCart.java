package com.demo.Aop;

import org.springframework.stereotype.Component;
@Component
public class ShoppingCart {
	public String checkout(String Cart) {
		//System.out.println(Cart);
		System.out.println("Checkout Method Executing...");
		return "The One Which You Ordered Is "+Cart;
	}
}
