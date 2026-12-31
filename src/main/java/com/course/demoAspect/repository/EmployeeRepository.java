package com.course.demoAspect.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.demoAspect.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {}