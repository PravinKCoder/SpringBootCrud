package com.code.springboot.employee.dao;

import com.code.springboot.employee.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDaoJpaImpl implements EmployeeDao {


    private EntityManager entityManager;

    @Autowired
    public EmployeeDaoJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findAll() {
        // create query
        TypedQuery<Employee> typedQuery = entityManager.createQuery("from Employee", Employee.class);

        // execute query and get result list
        List<Employee> employees = typedQuery.getResultList();

        // return result
        return employees;

    }

    @Override
    public Employee findById(long id) {
        Employee employee = entityManager.find(Employee.class,id);
        return employee;
    }


    @Override
    public Employee save(Employee employee) {
        Employee dbEmpployess = entityManager.merge(employee);
        return dbEmpployess;
    }

    @Override
    public void deleteById(long id) {
        Employee employee = entityManager.find(Employee.class,id);
        entityManager.remove(employee);
    }
}
