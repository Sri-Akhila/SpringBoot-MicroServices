package com.webapp.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webapp.customer.model.Customer;

@Repository
public interface CutomerRepository extends JpaRepository<Customer,Integer>{

}
