package com.poc.employes.controller;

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

import com.poc.employes.entity.EmployeeEntity;
import com.poc.employes.service.EmployeService;

import jakarta.persistence.PostUpdate;

@RestController
@RequestMapping("/emp")
public class EmployeController {
	
	@Autowired
	private EmployeService employeService;
	
	@GetMapping("/all-employes")
	public List<EmployeeEntity> getAllEmps() {
		return employeService.getAllEmps();
	}
	
	@PostMapping("/create-emp")
	public EmployeeEntity createEmploye(@RequestBody EmployeeEntity employeEntity) {
		return employeService.createEmploye(employeEntity);	
	}
	
	
	@GetMapping("/empbyid/{id}")
	public EmployeeEntity getEmpById(@PathVariable int id) {
		return employeService.getEmpById(id);		
	}
	
	
	@DeleteMapping("delete-emp/{id}")
	public String deleteEmp(@PathVariable int id) {
		
		return employeService.deleteEmploye(id);
		
	}
	
	@PutMapping("/update-emp/{id}")	
	public String updateEmploye(@PathVariable int id, @RequestBody EmployeeEntity empInfo) {
		return employeService.updateEploye(id, empInfo);
		
	}
	

}
