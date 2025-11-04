package com.mindprove.entity;

import jakarta.persistence.*;

@Entity(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long departId;

    private String departName;

    public Department() {
    }

    public Department(Long departId, String departName) {
        this.departId = departId;
        this.departName = departName;
    }

    public Long getDepartId() {
        return departId;
    }

    public void setDepartId(Long departId) {
        this.departId = departId;
    }

    public String getDepartName() {
        return departName;
    }

    public void setDepartName(String departName) {
        this.departName = departName;
    }
}
