package com.valeriavgo.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.valeriavgo.demo.Model.Usuario;
import com.valeriavgo.demo.Model.Dto.UsuarioDto;
import com.valeriavgo.demo.Service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

/**
 * Controlador de Usuarios:
 * 
 * Esta clase se encarga de manejar las solicitudes HTTP relacionadas con los usuarios,
 * incluyendo crear, actualizar , eliminar información de usuarios)
 * se comunica con la clase UsuarioService para realizar la logica de negocio.
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    @Operation(summary = "Crear usuarios")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description  = "Usuario creado correctamente"),
        @ApiResponse(responseCode = "400", description = "Usuario No Creado")
    })
    @PostMapping
    public UsuarioDto crearUsuario(@RequestBody Usuario usuario) {
        return usuarioService.crearUsuario(usuario);
    }

    @Operation(summary = "Eliminar usuario por id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario eliminado correctamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @DeleteMapping("/{id}")
    public void eliminarUsuario(@PathVariable String id) {
        usuarioService.eliminarUsuario(id);
    }

    @Operation(summary = "Actualizar usuario por id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @PutMapping("/{id}")
    public UsuarioDto actualizarUsuario(@PathVariable String id,
            @RequestBody Usuario Usuario) {
        return usuarioService.actualizarUsuario(id, Usuario);
    }

    @Operation(summary = "Mostrar usuario por id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("/{id}")
    public UsuarioDto mostrarUsuario(@PathVariable String id) {
        return usuarioService.encontrarUsuario(id);
    }

    @Operation(summary = "Mostrar todos los usuarios")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuarios encontrados"),
        @ApiResponse(responseCode = "404", description = "Usuarios no encontrados")
    })
    @GetMapping
    public List<UsuarioDto> mostrarUsuarios() {
        return usuarioService.encontrarUsuarios();

    }

}
