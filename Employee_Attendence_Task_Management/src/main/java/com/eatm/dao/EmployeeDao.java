package com.eatm.dao;

import java.util.List; 


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.eatm.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
@Component

public class EmployeeDao {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private EntityTransaction entityTransaction;

    // Save Employee
   
    public Employee saveEmployee(Employee employee) {
        entityTransaction.begin();
        entityManager.persist(employee);
        entityTransaction.commit();
        return employee;
    }

    // Fetch Employee by Id
    public Employee getEmployeeById(long employeeId) {
        return entityManager.find(Employee.class, employeeId);
    }

    // Update Employee
    public Employee updateEmployee(Employee employee) {
        entityTransaction.begin();
        Employee updated = entityManager.merge(employee);
        entityTransaction.commit();
        return updated;
    }

    // Delete Employee
    public boolean deleteEmployee(int id) {
        Employee employee = entityManager.find(Employee.class, id);
        if (employee != null) {
            entityTransaction.begin();
            entityManager.remove(employee);
            entityTransaction.commit();
            return true;
        }
        return false;
    }

    // Fetch Employee by email and password
    public Employee fetchEmployeeByEmailAndPassword(String email, String password) {
        Query query = entityManager.createQuery("SELECT e FROM Employee e WHERE e.email = ?1 AND e.password = ?2");
        query.setParameter(1, email);
        query.setParameter(2, password);

        List<Employee> list = query.getResultList();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }
    public List<Employee>fetchAllDeveloper(){
    	Query query=entityManager.createQuery("select e from Employee e where e.role='developer'");
    	List<Employee> list=query.getResultList();
    	return list;
    }
    
 // delete employee by id
    public boolean deleteEmployeeById(long employeeId) {
        Employee emp = entityManager.find(Employee.class, employeeId);
        if (emp != null && "developer".equalsIgnoreCase(emp.getRole())) {
            entityTransaction.begin();
            entityManager.remove(emp);
            entityTransaction.commit();
            return true;
        }
        return false;
    }

}
