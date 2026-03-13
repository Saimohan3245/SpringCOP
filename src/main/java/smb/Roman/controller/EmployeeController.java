package smb.Roman.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import smb.Roman.exception.ResourceNotFoundException;
import smb.Roman.model.Employee;
import smb.Roman.repository.EmployeeRepo;

import javax.swing.text.html.parser.Entity;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @Autowired
    private EmployeeRepo employeeRepo;

   @GetMapping
   public List<Employee> getAllEmployees() {
       return employeeRepo.findAll();
   }
   @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
       return employeeRepo.save(employee);
   }
   @GetMapping("{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
       Employee employee=employeeRepo.findById(id)
               .orElseThrow(()-> new ResourceNotFoundException("Employee no exit "+id));
             return ResponseEntity.ok(employee);
   }
   @PutMapping("{id}")
   public ResponseEntity<Employee> updateEmployee( @PathVariable Long id, @RequestBody Employee employeeDetails) {
       Employee updateEmployee = employeeRepo.findById(id)
               .orElseThrow(() -> new ResourceNotFoundException("Employee not exist" + id));
       updateEmployee.setFirstname((employeeDetails.getFirstname()));
       updateEmployee.setLastname(employeeDetails.getLastname());
       updateEmployee.setEmailId(employeeDetails.getEmailId());
       employeeRepo.save(updateEmployee);
       return ResponseEntity.ok(updateEmployee);
   }
   @DeleteMapping
    public ResponseEntity<HttpStatus> deleteEmployee(@PathVariable long id){
       Employee employee =employeeRepo.findById(id)
               .orElseThrow(() -> new ResourceNotFoundException("Employee not found"+id));
       employeeRepo.delete(employee);
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
   }

   }

