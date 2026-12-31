package com.course.demoAspect.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.course.demoAspect.entity.Employee;
import com.course.demoAspect.repository.EmployeeRepository;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    public Employee save(Employee newEmployee){
        if (newEmployee==null){
            throw new IllegalArgumentException("Dados do novo empregado não informado");
        }

        return employeeRepository.save(newEmployee);
    }

    public void delete(Long employeeId){
        if (employeeId==null){
            throw new IllegalArgumentException("ID do empregado para deletar não informado");
        }

        Optional<Employee> employee = employeeRepository.findById(employeeId);
        if (employee.isPresent()){
            employeeRepository.delete(employee.get());
        }

        return;
    }
}