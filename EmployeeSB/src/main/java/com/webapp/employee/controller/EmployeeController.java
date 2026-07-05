package com.webapp.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.webapp.employee.Employee.Employee;
import com.webapp.employee.repository.EmployeeRepository;

@Controller
public class EmployeeController {
	
	@Autowired
	EmployeeRepository employeeRepo;
	
	@RequestMapping("/home")
	public String Home(){
		return "index.jsp";
	}
	
	@RequestMapping("/addEmp")
	public String createEmp(Employee emp) {
		employeeRepo.save(emp);
		return "index.jsp";
	}
}
