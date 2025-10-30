package com.example.demo.controller;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.EmployeeEntity;
import com.example.demo.repository.EmpRepository;

@RestController
public class EmploController {
@Autowired
public EmpRepository repository;
private Object eid;
	@PostMapping("/saveData")
	public EmployeeEntity saveAllData(@RequestBody EmployeeEntity employee) {
		return repository.save(employee);
	}
	@GetMapping("/getAllDetails")
	public List<EmployeeEntity> getAllData() {
		return repository.findAll();
	}
	@GetMapping("/getById")
	public       Optional<EmployeeEntity> getById(@RequestParam Long eid) {
		return repository.findById(eid);
	}
	@DeleteMapping("/deleteById")
	public void  deleteById(@RequestParam Long eid) {
		 repository.deleteById(eid);
	}
	@PutMapping("/updateData")
	public String updateData(@RequestParam Long eid,@RequestParam String ename,@RequestParam String email) {
		return repository.updateNameEmail(ename,email);
	}
	@GetMapping("/getAll")
	public List<EmployeeEntity> getAllInfo() {
		return  repository.findAll().stream().filter(e->(e.getDepartment().equals("HR"))).collect(Collectors.toList());
		
     }
	@GetMapping("/getBySalary")
	public List<EmployeeEntity> getBySalary() {
		return repository.findAll().stream().filter(e->(e.getEsalary())>50000).collect(Collectors.toList());
	}
	@PutMapping("/updateUser")
	public ResponseEntity<EmployeeEntity> updateUser(@RequestParam Long eid, @RequestBody EmployeeEntity updatedUser) {
		
		EmployeeEntity use=repository.findById(eid).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		
		
		use.setEsalary(updatedUser.getEsalary());
		EmployeeEntity user=repository.save(use);
	          return ResponseEntity.ok(user);
	    
	}
	@PutMapping("/updateDepartment")
public ResponseEntity<EmployeeEntity> updateDepartment(@RequestParam Long eid, @RequestBody EmployeeEntity updatedUser) {
		
		EmployeeEntity use=repository.findById(eid).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		
		
		use.setDepartment(updatedUser.getDepartment());
		EmployeeEntity user=repository.save(use);
	          return ResponseEntity.ok(user);
	    
	}
	@GetMapping("/getCount")
	public  long getCount() {
		return repository.count();
	}
	@GetMapping("/getMax")
	public Optional<EmployeeEntity> getMax() {
		return repository.findAll().stream().max(Comparator.comparing(EmployeeEntity::getEsalary));
	}
	@DeleteMapping("/deleteData")
	public void deleteData() {
		repository.deleteAll();
	}
	
}
