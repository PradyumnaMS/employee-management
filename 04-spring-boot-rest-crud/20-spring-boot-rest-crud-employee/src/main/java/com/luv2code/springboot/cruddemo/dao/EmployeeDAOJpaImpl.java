package com.luv2code.springboot.cruddemo.dao;

import com.luv2code.springboot.cruddemo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class EmployeeDAOJpaImpl implements EmployeeDAO {
//    define field for entity manager
    private EntityManager entityManager;

    //    set up constructor injection
    @Autowired
    public EmployeeDAOJpaImpl(EntityManager theEntityManager) {
        entityManager = theEntityManager;
    }


    @Override
    public List<Employee> findAll() {
//        create a query
        TypedQuery<Employee> query = entityManager.createQuery("from Employee", Employee.class);

//        excecute query and get result list
        List<Employee> employees = query.getResultList();

//        return the result
        return employees;
    }

    @Override
    public Employee findById(int theId) {

//        get employee
        Employee theEmployee = entityManager.find(Employee.class, theId);

//        return employee
        return theEmployee;
    }

    @Override
    public Employee save(Employee theEmployee) {

//        save the employee
        Employee dbEmployee = entityManager.merge(theEmployee);

//        return employee
        return dbEmployee;
    }

    @Override
    public void deleteById(int theId) {
//        find the employee by Id
        Employee theEmployee = entityManager.find(Employee.class, theId);

//        remove employee
        entityManager.remove(theEmployee);
    }
}
