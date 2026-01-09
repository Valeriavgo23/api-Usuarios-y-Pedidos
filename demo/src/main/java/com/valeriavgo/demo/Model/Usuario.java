package com.valeriavgo.demo.Model;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * Entidad que representa a un Usuario  dentro del sistema.
 * Contiene la información básica almacenada en la base de datos.
 */
@Document(collection = "usuarios")
public class Usuario {

    @Field(name = "nombre_usuario")
    private String name;
    @Field(name = "correo_electronico")
    private String email;
    @Field(name = "edad_usuario")
    private Integer edad;

    public Usuario(String name, String email, Integer edad) {

        this.name = name;
        this.email = email;
        this.edad = edad;
    }

    public Usuario() {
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

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

}
