package com.desafio01.ComponenteseInjecao.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.desafio01.ComponenteseInjecao.enteties.Order;

@Service
public class ShippingService {
	
	public double shipment(Order order) {
		if(order.getBasic() < 100) {
			return 20;
		}else if(order.getBasic() > 100 && order.getBasic() < 200) {
			return 12;
		}else {			
			return 0;
		}
	}
}
