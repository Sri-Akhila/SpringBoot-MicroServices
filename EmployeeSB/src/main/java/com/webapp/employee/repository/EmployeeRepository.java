package com.webapp.employee.repository;

import org.springframework.data.repository.CrudRepository;

import com.webapp.employee.Employee.Employee;

public interface EmployeeRepository extends CrudRepository<Employee,Integer>{

}
