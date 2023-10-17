
package com.boeing.seatbooking.contoller;


import com.boeing.seatbooking.Entity.Employee;
import com.boeing.seatbooking.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Get all employees
    @GetMapping("")
    public List<Employee> getAllEmployees() {
        return this.employeeService.getAll();
    }
}

    // Get employee by ID
  //  @GetMapping("/{id}")
   // public Optional<Employee> getEmployeeById(@PathVariable Integer id) {
     //   return this.employeeService.getById(id);
   // }

//     Create new employee
//  @PostMapping("/")
//   public void createEmployee(@RequestBody employee emp) {
//       return this.employeeService.saveEmployee(emp);
//    }

    // Update employee
  //  @PutMapping("/{id}")
  //  public void updateEmployee(@PathVariable int id, @RequestBody Employee emp) {
   //     emp.setEmployeeId(id);
    //    employeeService.updateEmployee(emp);


    //    // Delete employee by ID
   // @DeleteMapping("/{id}")
   // public void deleteEmployee(@PathVariable int id) {
       // employeeService.deletemployeeById(id);
   // }

