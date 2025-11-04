package com.mindprove.controller;

import com.mindprove.entity.Department;
import com.mindprove.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/get-department")
    public Department getDepartment(@PathVariable Long id){
        return departmentService.getDepartment(id);
    }

    @Query("select departName from department where departName=IT and " +
            "{select min(salary) as minSalary from employee}")
    public Department getDepartmentByName(@RequestBody String name){
        return departmentService.getDepartmentByName(name);
    }






}
