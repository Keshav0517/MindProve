package com.mindprove.repository;

import com.mindprove.entity.Department;
import com.mindprove.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Long, Department> {


    public Employee findById(Long id);
}
