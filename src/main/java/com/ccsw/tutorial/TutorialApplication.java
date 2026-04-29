package com.ccsw.tutorial;

import org.aspectj.weaver.ast.Or;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
public class TutorialApplication {

	public static void main(String[] args) {
		//SpringApplication.run(TutorialApplication.class, args);
        var orderService = new OrderService();
        //solo hacer para cosas opcionales, por si se te olvida
        orderService.setPaymentService(new PayPalPaymentService());
        orderService.placeOrder();
	}
}
