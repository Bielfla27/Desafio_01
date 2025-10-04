package com.desafio01.ComponenteseInjecao.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.desafio01.ComponenteseInjecao.enteties.Order;

@Service
public class OrderService {

	
	private ShippingService shippingService;
	
	public OrderService(ShippingService shippingService) {
	     this.shippingService = shippingService;
	}
	
	public double total(Order order) {
		  return order.getBasic() * (1 - order.getDiscount() / 100.0) 
		           + shippingService.shipment(order); 
	}
}
