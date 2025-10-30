package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.EmployeeEntity;

public interface EmpRepository extends JpaRepository<EmployeeEntity, Long> {

	@Query(value = "update employee_entity set ename = 'Bhargavi',email = 'b@gmail.com' where eid = ",nativeQuery = true)
	public String updateNameEmail(@RequestParam String ename,@RequestParam  String email);

	



}
