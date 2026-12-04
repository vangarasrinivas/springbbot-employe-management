package com.poc.employes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.poc.employes.entity.EmployeeEntity;

public interface EmployeRepository extends JpaRepository<EmployeeEntity, Integer> {

}
