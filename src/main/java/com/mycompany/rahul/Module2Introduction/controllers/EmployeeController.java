package com.mycompany.rahul.Module2Introduction.controllers;

import com.mycompany.rahul.Module2Introduction.DTO.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;

@RestController
@RequestMapping("/employees")
public class EmployeeController {


    @GetMapping("/name/{empName}")
    public String getEmployeeName(@PathVariable String empName) {
        return empName + " is the name";
    }

    @GetMapping
    public EmployeeDTO getEmployeeById(@RequestParam(required = false) Long id){
        return new EmployeeDTO(id,"Rahul Khandelwal","Male", LocalDate.now().withDayOfMonth(26).withMonth(5).withYear(2026),true);
    }

    
}
