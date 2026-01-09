package com.valeriavgo.demo.Model.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * UsuarioDto:
 * Objeto de transferencia de datos (DTO)
 * para enviar y recibir información relacionado con usuarios.
 * 
 */
public class UsuarioDto {

    @NotBlank(message = "Este campo no puede estar vacio")
    private String name;
    @NotBlank(message = "Este campo no puede estar vacio")
    private String email;
    @NotNull(message = "Este campo no puede estar vacio")
    private Integer edad;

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

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

}
