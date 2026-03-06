package com.lpu.security2.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.security2.Entity.Customer;
import com.lpu.security2.Service.CustomerService;

@RestController
public class CustomerController {
	
	private final CustomerService customerService;
	
	public CustomerController(CustomerService customerService) {
		super();
		this.customerService=customerService;
	}
	
	@PostMapping("/register")
	public Customer regiserCutmoer(@RequestBody Customer customer) {
		return customerService.register(customer);
	}
	
	@GetMapping("/home")
	public String homePage() {
		return "Home Page";
	}
	@GetMapping("/public")
	public String publicpage(){
		return "public page";
	}
	@GetMapping("/delete")
	public String deletec(){
		return "ONLY ADMIN";
	}
	
	@GetMapping("/update")
	public String upadtec(){
		return "BOTH ADMIN AND USER ";
	}
	
	@GetMapping("/findAll")
	public String findAllc(){
		return "ONLY ADMIN can find all";
	}
	
	@GetMapping("/AllCustomer")
	public List<Customer> allcustomer(){
		return customerService.findAllCutomer();
	}
	
	@DeleteMapping("/deletecust/{id}")
	public void deletecust(@PathVariable int id) {
		customerService.deleteCustomerByid(id);
	}
	
	@GetMapping("/customer/{id}")
	public Customer findbyid(@PathVariable int id) {
		return customerService.findCustmoerByid(id);
	}
	
	
	
	
}
