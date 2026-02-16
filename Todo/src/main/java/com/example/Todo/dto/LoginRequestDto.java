package com.example.Todo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDto {

    private String id;
    private String title;
    private String description;
    private boolean completed;

}
