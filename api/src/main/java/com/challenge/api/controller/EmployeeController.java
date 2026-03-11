package com.challenge.api.controller;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/* 
REST controller for employee-related API endpoints.

    This class is responsible only for handling HTTP request/response behavior:
    routing requests, reading headers/path variables/request bodies, and delegating
    work to the service layer.

    Base route: /api/v1/employee
 ─────────────────────────────────────────────────────────  */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    // Service layer dependency used to handle employee business logic.
    private final EmployeeService service;

    // Constructor injection (Spring automatically provides an EmployeeService bean when creating this controller)
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    /* Returns All Employees 
        This endpoint expects an Authorization header containing the demo
        Bearer token. The controller passes the header value to the service
        layer, which performs token validation.*/
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Employee> getAllEmployees(
            @RequestHeader(name = "Authorization", required = false) String authHeader) {
        return service.findAll(authHeader);
    }

    // Retrieves a single employee by UUID
    @GetMapping("/{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        return service.findOne(uuid);
    }

    /* Creates a new employee from the request body
        The incoming JSON payload is automatically mapped by Spring into a
        CreateEmployeeRequest DTO. The controller then passes that DTO to the
        service layer for validation, employee creation, and persistence. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(@RequestBody CreateEmployeeRequest request) {
        return service.create(request);
    }
}
