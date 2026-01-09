package com.valeriavgo.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.valeriavgo.demo.Model.Pedido;
import com.valeriavgo.demo.Model.Dto.PedidoDto;
import com.valeriavgo.demo.Repository.PedidoRepository;

@Service
/**
 * Servicio encargado de la gestión  de pedidos.
 * Contiene la lógica de negocio y coordina la interacción 
 * entre controladores y repositorios.
 */
public class PedidoService {

    private final PedidoRepository pedidos;

    public PedidoService(PedidoRepository pedidos) {
        this.pedidos = pedidos;
    }

    /**
     * Crea un nuevo pedido en el sistema.
     * @param pedido datos del pedido a registrar
     * @return pedido creado en la base de datos
     * @throws RuntimeException si algun dato del pedido es nulo
     */
    public PedidoDto crearPedido(Pedido pedido) {
        if (pedido.getProductos() == null) {
            throw new RuntimeException("Este pedido aun no cuenta con productos");
        }
        Pedido pedidoSave = pedidos.save(pedido);
        return toDto(pedidoSave);
    }

    /**
     * Elimina un pedido del sistema
     * @param id recibe el id del pedido a eliminar
     */
    public void eliminarPedido(String id) {
        Pedido pedidoAEliminar = pedidos.findById(id)
                .orElseThrow(() -> new RuntimeException("El pedido no existe"));
        pedidos.delete(pedidoAEliminar);
    }

    /**
     * Actualiza un pedido del sistema
     * @param id recibe el id del pedido a actualizar
     * @param pedido recibe el pedido con los datos a modificar
     * @return pedido actualizado.
     */
    public PedidoDto actualizarPedido(String id, Pedido pedido) {
        Pedido pedidoActualizar = pedidos.findById(id)
                .orElseThrow(() -> new RuntimeException("El pedido no existe"));
        pedidoActualizar.setProductos(pedido.getProductos());
        pedidoActualizar.setFecha(pedido.getFecha());
        Pedido pedidoSave = pedidos.save(pedidoActualizar);
        return toDto(pedidoSave);
    }

    /**
     * Busca un pedido dentro del sistema
     * @param id recibe el id del pedido a buscar
     * @return pedido encontrado
     */
    public PedidoDto verPedido(String id) {
        Pedido pedidoBuscar = pedidos.findById(id)
                .orElseThrow(() -> new RuntimeException("El pedido no existe"));
        return toDto(pedidoBuscar);

    }

    /**
     * Ver todos los pedidos del sistema
     * @return los pedidos existentes dentro del sistema
     */
    public List<PedidoDto> verPedidos() {
        return pedidos.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

     /**
      * Transforma un Pedido a un PedidoDto
      * @param pedido recibe el pedido completo
      * @return pedidoDto
      */
    private PedidoDto toDto(Pedido pedido) {
        PedidoDto pedidoDto = new PedidoDto();
        pedidoDto.setFecha(pedido.getFecha());
        pedidoDto.setProductos(pedido.getProductos());
        pedidoDto.setTotal(pedido.getTotal());
        return pedidoDto;
    }
}
