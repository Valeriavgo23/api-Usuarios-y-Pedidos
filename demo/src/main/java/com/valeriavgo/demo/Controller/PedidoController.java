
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

import com.valeriavgo.demo.Model.Pedido;
import com.valeriavgo.demo.Model.Dto.PedidoDto;
import com.valeriavgo.demo.Service.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("api/pedidos")
/**
 * Controlador de Pedidos:
 * 
 * Esta clase se encarga de manejar las solicitudes HTTP relacionadas con los pedidos,
 * incluyendo crear, actualizar , eliminar información de pedidos)
 * se comunica con la clase PedidoService para realizar la logica de negocio.
 */
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @Operation(summary = "Crear Pedidos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description  = "Pedido creado correctamente"),
        @ApiResponse(responseCode = "400", description = "Pedido No Creado")
    })
    @PostMapping
    public PedidoDto crearPedido(@RequestBody Pedido pedido) {
        return pedidoService.crearPedido(pedido);
    }

    @Operation(summary = "Actualizar pedido por id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pedido actualizado correctamente"),
        @ApiResponse(responseCode = "404", description = "Pedido no encontrado")
    })
    @PutMapping("/{id}")
    public PedidoDto actualizarPedido(@PathVariable String id, @RequestBody Pedido pedido) {
        return pedidoService.actualizarPedido(id, pedido);
    }

    @Operation(summary = "Eliminar pedido por id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pedido eliminado correctamente"),
        @ApiResponse(responseCode = "404", description = "Pedido no encontrado")
    })
    @DeleteMapping("/{id}")
    public void eliminarPedido(@PathVariable String id) {
        pedidoService.eliminarPedido(id);
    }

    @Operation(summary = "Buscar pedido por id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pedido encontrado"),
        @ApiResponse(responseCode = "404", description = "Pedido no encontrado")
    })
    @GetMapping("/{id}")
    public PedidoDto buscarPedido(@PathVariable String id) {
        return pedidoService.verPedido(id);
    }

    @Operation(summary = "Buscar todos los pedidos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pedidos encontrados"),
        @ApiResponse(responseCode = "404", description = "Pedidos no encontrados")
    })
    @GetMapping
    public List<PedidoDto> buscarPedidos() {
        return pedidoService.verPedidos();
    }

}
