package com.tejasandjava.repository;

import java.util.List;

import org.springframework.data.domain.Sort.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import com.tejasandjava.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

	
	//findBy  custome methods
	
	List<Employee> findByName(String name);
	
	List<Employee> findByDep(String dep);
	
	List<Employee> findByCity(String city);
	
	List<Employee> findByGender(String gender);
	
	List<Employee> findByNameOrDep(String name, String dep);

	List<Employee> findByNameAndDep(String name, String dep);
	
	List<Employee> findBySalaryGreaterThan(double salary);

	List<Employee> findBySalaryLessThan(double salary);

	List<Employee> findByNameStartingWith(String s);
	
	List<Employee> findByNameEndingWith(String s);
	
	List<Employee> findByNameContains(String s);


}
