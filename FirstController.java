package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {
	
	@GetMapping("/hello")
	String sayHello() {
		return "Hello from hello endpoint"; 
	}
	
	@PostMapping("/post")
	String postEnd(@RequestBody Order order) {
		StringBuilder sb = new StringBuilder("Order details:\n");
		sb.append("Customer name: " + order.getCustomerName() + "\n");
		sb.append("Item name: " + order.getProductName() + "\n");
		
		return sb.toString();
	}
	
	@PostMapping("/post1")
	String postEnd1(@RequestBody OrderRecord order) {
		return order.customerName();
	}
	
	@GetMapping("/get/{var1}/{var2}")
	String getPara(@PathVariable("var1") String para1, @PathVariable("var2") String para2) {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append("Parameter 1: " + para1);
		stringBuilder.append("\nParameter 2: " + para2);
		
		return stringBuilder.toString();
	}
	
	@GetMapping("/getMapping")// url: getMapping?firstName=ABC&lastName=DEF
	String getMapping(@RequestParam("firstName")String firstName, @RequestParam("lastName")String lastName) {
		return firstName + " " + lastName;
	}
}
