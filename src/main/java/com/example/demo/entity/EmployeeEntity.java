package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EmployeeEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long eid;
private String ename;
private String email;
private Long esalary;
private String department;
public Long getEid() {
	return eid;
}
public void setEid(Long eid) {
	 this.eid = eid;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public String getDepartment() {
	return department;
}
public void setDepartment(String department) {
	this.department = department;
}
public Long getEsalary() {
	return esalary;
}
public void setEsalary(Long esalary) {
	this.esalary = esalary;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}


}
