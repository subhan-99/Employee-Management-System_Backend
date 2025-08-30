package com.emscrudapp.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.emscrudapp.entity.Employee;
import com.emscrudapp.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) { 
    	this.employeeService = employeeService; }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
    	return employeeService.saveEmployee(employee); }

    @GetMapping
    public List<Employee> getAllEmployees() { 
    	return employeeService.getAllEmployees(); }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) { 
    	return employeeService.getEmployeeById(id); }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee employee) {
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }
}