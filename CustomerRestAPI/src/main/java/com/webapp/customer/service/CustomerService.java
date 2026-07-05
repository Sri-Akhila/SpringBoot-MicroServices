package com.webapp.customer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webapp.customer.exception.ResourceNotFoundException;
import com.webapp.customer.model.Customer;
import com.webapp.customer.repository.CutomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	CutomerRepository customerRepo;
	
	public Customer addcustomer(Customer customer) {
		return customerRepo.save(customer);
		
	}
	
	//All customers
	public List<Customer> fetchallcust(){
		List<Customer> allcust= customerRepo.findAll();
		if(allcust.isEmpty()) {
			throw new ResourceNotFoundException("No Records Found");
		}
		return allcust;
	}
	
	//Customer by Id
	public Customer findCustById(int custid) {
		return customerRepo.findById(custid).orElseThrow(()->new ResourceNotFoundException("Id Not Found"));
	}
	
	//Update Customer
	public Customer updatecustomer(Customer customer) {
		Customer oldcust=customerRepo.findById(customer.getCustId()).orElseThrow(()->new ResourceNotFoundException("Id Not Found"));
		oldcust.setCustName(customer.getCustName());
		oldcust.setCustAddress(customer.getCustAddress());
		customerRepo.save(oldcust);
		return oldcust;
	}
	
	//Delete Customer
	public String deleteCustomer(int custid) {
		Customer dltcust=customerRepo.findById(custid).orElseThrow(()->new ResourceNotFoundException("Id Not Found"));
		customerRepo.delete(dltcust);
		//customerRepo.deleteById(custid);
		return "Record deleted Successfully";
	}
}
