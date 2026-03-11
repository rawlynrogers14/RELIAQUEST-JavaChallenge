package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.repository.EmployeeRepositoryLocal;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/* 
SERVICE LAYER (business rules, validation, orchestration)
    Verifies the demo token
    Builds Employee objects
    Delegates persistence to the repository
───────────────────────────────────────────────────────── */
@Service
public class EmployeeService {

    private final EmployeeRepositoryLocal repo;

    // Constructor injection
    public EmployeeService(EmployeeRepositoryLocal repo) {
        this.repo = repo;
    }

    // Validates the Authorization header and demo token
    private void verifyToken(String authHeader) {
        final String REQUIRED_PREFIX = "Bearer ";
        final String EXPECTED_TOKEN  = "employees-r-us-demo-token";
        if (authHeader == null || !authHeader.startsWith(REQUIRED_PREFIX)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                    "Missing or malformed Authorization header");
        }
        String token = authHeader.substring(REQUIRED_PREFIX.length()).trim();
        if (!EXPECTED_TOKEN.equals(token)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token");
        }
    }
    // Returns all employees after verifying the token
    public List<Employee> findAll(String authHeader) {
        verifyToken(authHeader);
        return repo.findAll();
    }
    // Retrieves a single employee by UUID
    public Employee findOne(UUID id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }
    // Creates a new employee from the request DTO
    public Employee create(CreateEmployeeRequest request) {
        if (request.getFirstName() == null || request.getLastName() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing required fields");
        }

        Employee employee = new EmployeeImpl();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(request.getFirstName() + " " + request.getLastName());
        employee.setJobTitle(request.getJobTitle());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        employee.setAge(request.getAge());
        employee.setContractHireDate(Instant.now());

        return repo.save(employee);
    }
}