package com.code.springboot.employee.entity;

import com.code.springboot.employee.dao.EmployeeDao;
import com.code.springboot.employee.request.EmployeeRequest;
import com.code.springboot.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeDao employeeDao;

    @Autowired
    public EmployeeServiceImpl(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    public List<Employee> findAll() {
        return employeeDao.findAll();
    }

    @Override
    public Employee findById(long id) {
        Employee employee = employeeDao.findById(id);
        return employee;
    }

    @Transactional
    @Override
    public Employee save(EmployeeRequest employeeRequest) {
        Employee employee = converToEmployee(0L, employeeRequest);
        return employeeDao.save(employee);
    }

    @Transactional
    @Override
    public Employee update(long id, EmployeeRequest employeeRequest) {
        Employee employee = converToEmployee(id, employeeRequest);
        return employeeDao.save(employee);
    }

    @Override
    public Employee converToEmployee(long id, EmployeeRequest employeeRequest) {
       /* Employee employee = new Employee(
                employeeRequest.getFirstName(),
                employeeRequest.getLastName(),
                employeeRequest.getEmail()
        );
        employee.setId(id);   // optional
        return employee;*/
        return new Employee(id,employeeRequest.getFirstName(),employeeRequest.getLastName(),employeeRequest.getEmail());
    }

    @Transactional
    @Override
    public void deleteById(long id) {
        employeeDao.deleteById(id);
    }
}
