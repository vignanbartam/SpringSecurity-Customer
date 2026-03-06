package com.lpu.security2.Service;

import java.util.List;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.lpu.security2.Entity.Customer;
import com.lpu.security2.Repository.CustomerRepo;

@Service
public class CustomerService {
	
	private final CustomerRepo repo;
	private final PasswordEncoder pass;
	
	public CustomerService(CustomerRepo repo,PasswordEncoder pass) {
		super();
		this.repo=repo;
		this.pass=pass;
	}
	//Encrypting the password
	public Customer register(Customer customer) {
		String pasw = pass.encode(customer.getPassword());
		customer.setPassword(pasw);
		return repo.save(customer);
		
	}
	@PostAuthorize("returnObject.name == authentication.name")
	public Customer findCustmoerByid(int id) {
		return repo.findById(id).get();
	}
	public void deleteCustomerByid(int id) {
		repo.deleteById(id);
	}
	@PreAuthorize("hasRole('ADMIN')")
	public List<Customer> findAllCutomer(){
		return repo.findAll();
	}
	

}
