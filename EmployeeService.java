package com.mindprove.service;

import com.mindprove.entity.Employee;
import com.mindprove.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee getEmployee(Long id){
        return employeeRepository.findById(id);
    }

}
