package com.webapp.customer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webapp.customer.model.Customer;
import com.webapp.customer.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	@Autowired
	CustomerService customerService;
	
	@PostMapping("/addcustomer")
	public Customer addcustomer(@RequestBody Customer customer) {
		return customerService.addcustomer(customer);
	}
	
	@GetMapping("/fetchall")
	public List<Customer> fetchallcust(){
		return customerService.fetchallcust();
	}
	
	@GetMapping("/fetchById/{custid}")
	public Customer findCustById(@PathVariable int custid) {
		return customerService.findCustById(custid);
	}
	
	@PutMapping("updatecust")
	public Customer updatecustomer(@RequestBody Customer customer) {
		return customerService.updatecustomer(customer);
	}
	
	@DeleteMapping("/deletecust/{custid}")
	public String deleteCustomer(@PathVariable int custid) {
		return customerService.deleteCustomer(custid);
	}
}
