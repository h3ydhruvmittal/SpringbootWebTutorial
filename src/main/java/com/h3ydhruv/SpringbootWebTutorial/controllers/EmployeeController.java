package com.h3ydhruv.SpringbootWebTutorial.controllers;

import com.h3ydhruv.SpringbootWebTutorial.dto.EmployeeDTO;
import com.h3ydhruv.SpringbootWebTutorial.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
//    @GetMapping("/secret")
//    public String getMySecretMessage(){
//        return "Secret Message: ansoa8232h2i4294";
//    }

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<Optional<EmployeeDTO>> getEmployeeById(@PathVariable Long employeeId){
        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeById(employeeId);
        if(employeeDTO.isEmpty()) throw new NoSuchElementException("No Such Employee Found with given ID, Please Check again!!!");
        return ResponseEntity.ok(employeeDTO);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleEmployeeNotFound(NoSuchElementException exception){
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

//    @GetMapping("/{name}")
//    public List<EmployeeDTO> getEmployeeByEmail(@PathVariable String name){
//        return employeeService.getEmployeeByEmail(name);
//    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
        return  ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO>  createEmployee(@RequestBody @Valid EmployeeDTO inputEmployee){
        EmployeeDTO createdEmployee = employeeService.createEmployee(inputEmployee);
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
    }

    @PutMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody @Valid EmployeeDTO updatedEmployeeData, @PathVariable Long employeeId){
        return ResponseEntity.ok(employeeService.updateEmployeeById(employeeId,updatedEmployeeData)) ;
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable Long employeeId){
        return employeeService.deleteEmployeeById(employeeId);
    }

    @PatchMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeByID(@PathVariable Long employeeId,
                                                 @RequestBody Map<String,Object> partialEmployeeData
    ){
        EmployeeDTO employeeDTO =  employeeService.updatePartialEmployeeByID(employeeId, partialEmployeeData);
        if(employeeDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDTO);
    }
}
