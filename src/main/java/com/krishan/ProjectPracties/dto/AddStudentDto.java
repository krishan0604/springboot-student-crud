package com.krishan.ProjectPracties.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddStudentDto {

    @NotBlank(message = "name is reqired")
    @Size(min = 3,max = 40,message = "name lengtth should 3 to 40 characters")
    private String name;
    @Email
    @NotBlank(message = "email is reqired")
    private String email;

    public AddStudentDto() {
    }

    public AddStudentDto( String name, String email) {

        this.name = name;

        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
