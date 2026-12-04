package com.poc.employes.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.poc.employes.entity.EmployeeEntity;
import com.poc.employes.repository.EmployeRepository;

@Service
public class EmployeService {
	
	@Autowired
	private EmployeRepository employeRepository;
	
	public EmployeeEntity createEmploye(EmployeeEntity employeInfo) {
		return employeRepository.save(employeInfo);		
	}
	
	public List<EmployeeEntity> getAllEmps() {
		
		return employeRepository.findAll();
		
	}
	
	public EmployeeEntity getEmpById(int id) {
		return employeRepository.findById(id).orElse(null);
		
	}
	
	
	public String deleteEmploye(int id) {
		EmployeeEntity empInfo = employeRepository.findById(id).orElse(null);
		
		if(empInfo !=null) {
			employeRepository.deleteById(id);
			return "Emp deleted success";
			
		} else {
			return "Employe not found";
		}
	}
	
	public String updateEploye(int id, EmployeeEntity empInfo) {
		EmployeeEntity exisEmpInfo = employeRepository.findById(id).orElse(null);
		
		if(exisEmpInfo != null) {
			exisEmpInfo.setName(empInfo.getName());
			exisEmpInfo.setSalary(empInfo.getSalary());
			employeRepository.save(exisEmpInfo);
			
			return "Employe updated success";		
			
			
		} else {
			return "Employe not found";
		}
		
		
	}
	
 

}
