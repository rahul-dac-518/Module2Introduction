package com.mycompany.rahul.Module2Introduction.DTO;

import java.time.LocalDate;
import java.util.Date;

public class EmployeeDTO {
    private Long id;

    private String name;

    private String gender;

    private LocalDate doj;

    private Boolean isActive;

    public EmployeeDTO(){

    }

    public EmployeeDTO(Long id, String name, String gender, LocalDate doj, Boolean isActive) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.doj = doj;
        this.isActive = isActive;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDoj() {
        return doj;
    }

    public void setDoj(LocalDate doj) {
        this.doj = doj;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }
}
