package com.emscrudapp.service;

import java.util.List;
import com.emscrudapp.entity.Employee;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(int id);
    Employee updateEmployee(int id, Employee employee);
    void deleteEmployee(int id);
}


