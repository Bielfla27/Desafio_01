package com.desafio01.ComponenteseInjecao;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.desafio01.ComponenteseInjecao.enteties.Order;
import com.desafio01.ComponenteseInjecao.services.OrderService;



@SpringBootApplication
public class ComponenteseInjecaoApplication implements CommandLineRunner {

	private OrderService orderService;
	
	public ComponenteseInjecaoApplication(OrderService orderService) {
		this.orderService = orderService;
	}

	public static void main(String[] args) {
		SpringApplication.run(ComponenteseInjecaoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		//Employee employee = new Employee("Maria", 4000.0);
		//System.out.println(salaryService.netSalary(employee));
		Order order = new Order(1034, 150.00, 20.0 );
		System.out.printf("Pedido código %s%n", order.getCode());
		System.out.printf("Valor total %s%n", orderService.total(order));
		
		Order order1 = new Order(2282, 800.00, 10.0 );
		System.out.printf("Pedido código %s%n", order1.getCode());
		System.out.printf("Valor total %s%n", orderService.total(order1));
		
		Order order2 = new Order(1309, 95.90, 00.0 );
		System.out.printf("Pedido código %s%n", order2.getCode());
		System.out.printf("Valor total %s%n", orderService.total(order2));
		
	}

}
