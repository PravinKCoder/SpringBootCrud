package com.code.springboot.employee.dao;

import com.code.springboot.employee.entity.Employee;

import java.util.List;

public interface EmployeeDao {
    List<Employee> findAll();

    Employee findById(long id);
    Employee save(Employee employee);
    void deleteById(long id);
}

