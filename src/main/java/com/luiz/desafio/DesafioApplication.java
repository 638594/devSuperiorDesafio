package com.luiz.desafio;

import com.luiz.desafio.entities.Order;
import com.luiz.desafio.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {

	@Autowired
	private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(DesafioApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Order order = new Order(1309,95.90,0.0);
		System.out.println("Pedido codigo " + order.getCode());
		System.out.println("Valor total: R$ " +orderService.total(order) );

	}
}
