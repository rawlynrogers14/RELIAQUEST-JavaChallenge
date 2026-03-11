package com.challenge.api.repository;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;


/* 
REPOSITORY LAYER (local in-memory storage for the demo)
    Thread-safe map used to store employees
    Provides basic data access operations for employee records
─────────────────────────────────────────────────────────────────── */
@Repository
public class EmployeeRepositoryLocal {
    
    //Thread-safe in-memory storage keyed by employee UUID
    private final Map<UUID, Employee> store = new ConcurrentHashMap<>();

    public EmployeeRepositoryLocal() {
        //Create mock employees for demo porposes
        Employee tony = seedEmployee("Tony", "Stark", "Iron Man", "TonyStark@Avengers.com", 950000, 50);
        store.put(tony.getUuid(), tony);
        Employee steve = seedEmployee("Steve", "Rogers", "Captain America", "CPTAmerica@Avengers.com", 380000, 120);
        store.put(steve.getUuid(), steve);
        Employee clint = seedEmployee("Clint", "Barton", "Hawkeye", "Hawkeye@Avengers.com", 250000, 54);
        store.put(clint.getUuid(),clint);
        Employee bruce = seedEmployee("Bruce", "Banner", "Hulk", "HulkSmash@Avengers.com", 350000, 52);
        store.put(bruce.getUuid(), bruce);
    }
    // Helper method used to create demo employee records
    private Employee seedEmployee(String first, String last, String title, String email, int salary, int age) {
        Employee employee = new EmployeeImpl();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(first);
        employee.setLastName(last);
        employee.setFullName(first + " " + last);
        employee.setJobTitle(title);
        employee.setEmail(email);
        employee.setSalary(salary);
        employee.setAge(age);
        employee.setContractHireDate(Instant.now());
        return employee;
    }
    
    /* CRUD-ish methods */    

    public List<Employee> findAll() {
        return List.copyOf(store.values());
    }

    public Optional<Employee> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    public Employee save(Employee employee) {
        store.put(employee.getUuid(), employee);
        return employee;
    }
}

