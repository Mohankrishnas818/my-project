package com.boeing.seatbooking.service;

import com.boeing.seatbooking.Entity.Employee;
import com.boeing.seatbooking.Repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAll() {
        return this.employeeRepository.findAll();
    }

//    public Optional<Employee> getById(Integer id) {
//            return  this.employeeRepository.findById(id);
//    }
//
//    // Update employee
//    public void updateEmployee(Employee emp) {
//        employeeRepository.save(emp);
//    }
//
//    // Delete employee by ID
//
//
//    public void deleteemployeeById(int id) {
//        employeeRepository.deleteById(id);
//    }
}