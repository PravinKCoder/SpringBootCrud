package com.code.springboot.employee.entity;

import com.code.springboot.employee.dao.EmployeeDao;
import com.code.springboot.employee.dao.EmployeeRepository;
import com.code.springboot.employee.request.EmployeeRequest;
import com.code.springboot.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        Employee employee1 = null;
        if (employee.isPresent()) {
            employee1 = employee.get();
        } else {
            throw new RuntimeException("Did not find employee id - " + id);
        }
        return employee1;
    }

    @Transactional
    @Override
    public Employee save(EmployeeRequest employeeRequest) {
        Employee employee = converToEmployee(0L, employeeRequest);
        return employeeRepository.save(employee);
    }

    @Transactional
    @Override
    public Employee update(long id, EmployeeRequest employeeRequest) {
        Employee employee = converToEmployee(id, employeeRequest);
        return employeeRepository.save(employee);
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
        return new Employee(id, employeeRequest.getFirstName(), employeeRequest.getLastName(), employeeRequest.getEmail());
    }

    @Transactional
    @Override
    public void deleteById(long id) {
        employeeRepository.deleteById(id);
    }
}
