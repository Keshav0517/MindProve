package com.mindprove.repository;

import com.mindprove.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Long, Department> {


    Department findById(Long id);

    Department findByName(String name);

}
