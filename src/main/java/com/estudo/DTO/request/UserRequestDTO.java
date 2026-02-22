package com.estudo.DTO.request;

import jakarta.validation.constraints.NotBlank;

public class UserRequestDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String name;

    public UserRequestDTO(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
