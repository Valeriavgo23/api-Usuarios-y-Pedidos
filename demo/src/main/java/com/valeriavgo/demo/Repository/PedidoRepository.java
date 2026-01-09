package com.valeriavgo.demo.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.valeriavgo.demo.Model.Pedido;
/**
 * Repositorio encargado de las operaciones de persistencia 
 * para la entidad Pedido.
 */
@Repository
public interface PedidoRepository extends MongoRepository<Pedido, String> {

}
