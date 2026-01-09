package com.valeriavgo.demo.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.valeriavgo.demo.Model.Usuario;

/**
 * Repositorio encargado de las operaciones de persistencia
 * para la entidad Usuario.
 */
@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {

}
