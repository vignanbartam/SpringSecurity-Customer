package com.lpu.security2.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.lpu.security2.Entity.Customer;
import com.lpu.security2.Repository.CustomerRepo;

@Service
public class CustomerUserDetailsService implements UserDetailsService{
	
	@Autowired
	private CustomerRepo curepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Customer c =curepo.findByName(username);
		return new CustomerUserDetails(c);
	}
	
	

}
