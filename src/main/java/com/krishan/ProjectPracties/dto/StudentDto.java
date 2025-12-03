package com.krishan.ProjectPracties.dto;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data

public class StudentDto {


    private int id;
    private String name;
    private String email;

    public StudentDto() {
    }

    public StudentDto(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
