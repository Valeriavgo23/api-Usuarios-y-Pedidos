package com.valeriavgo.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.valeriavgo.demo.Model.Usuario;
import com.valeriavgo.demo.Model.Dto.UsuarioDto;
import com.valeriavgo.demo.Repository.UsuarioRepository;

@Service
/**
 * Servicio encargado de la gestión  de usuarios.
 * Contiene la lógica de negocio y coordina la interacción 
 * entre controladores y repositorios.
 */
public class UsuarioService {

    private final UsuarioRepository usuarios;

    public UsuarioService(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    /**
     * Registra a un nuevo usuario en el sistema
     * @param usuario datos del usuario a registrar
     * @return usuario guardado en el sistema
     * @throws RuntimeException si el usuario es nulo
     */
    public UsuarioDto crearUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new RuntimeException("Usuario no debe estar vacio");
        } else {
            Usuario usuarioSave = usuarios.save(usuario);
            return toDto(usuarioSave);
        }

    }

    /**
     * Elimina a un usuario dentro del sistema
     * @param id recibe el id del usuario a eliminar
     */
    public void eliminarUsuario(String id) {
        Usuario usuarioEliminar = usuarios.findById(id)
                .orElseThrow(() -> new RuntimeException("El usuario con el id: " + id + "No se pudo encontrar"));
        usuarios.delete(usuarioEliminar);
    }

    /**
     * Actualiza a un usuario dentro del sistema
     * @param id recibe el id del usuario a actualizar
     * @param usuario recibe los datos del usuario a modificar
     * @return usuario actualizado
     */
    public UsuarioDto actualizarUsuario(String id, Usuario usuario) {
        Usuario usuarioActualizar = usuarios.findById(id)
                .orElseThrow(() -> new RuntimeException("El usuario con el id: " + id + "No se pudo encontrar"));
        usuarioActualizar.setEdad(usuario.getEdad());
        usuarioActualizar.setEmail(usuario.getEmail());
        Usuario usuarioSave = usuarios.save(usuarioActualizar);
        return toDto(usuarioSave);
    }

    /**
     * Encontrar un usuario dentro del sistema
     * @param id recibe el id del usuario a buscar
     * @return usuario encontrado
     */
    public UsuarioDto encontrarUsuario(String id) {
        Usuario usuarioExistente = usuarios.findById(id)
                .orElseThrow(() -> new RuntimeException("El usuario con el id: " + id + "No se pudo encontrar"));
        return toDto(usuarioExistente);
    }

    /**
     * Ver todos los usuarios existente
     * @return  los usuarios existentes dentro del sistema
     */
    public List<UsuarioDto> encontrarUsuarios() {
        return usuarios.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    /**
     * Transforma un Usuario a un UsuarioDto
     * @param usuario datos del usuario
     * @return usuarioDto
     */
    private UsuarioDto toDto(Usuario usuario) {
        UsuarioDto usuarioDto = new UsuarioDto();
        usuarioDto.setEdad(usuario.getEdad());
        usuarioDto.setName(usuario.getName());
        usuarioDto.setEmail(usuario.getEmail());
        return usuarioDto;
    }
}
