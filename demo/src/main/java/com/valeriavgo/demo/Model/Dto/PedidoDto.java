package com.valeriavgo.demo.Model.Dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * PedidoDto: 
 * Objeto de transferencia de datos (DTO)
 * para enviar y recibir información relacionada con pedidos.
 */
public class PedidoDto {

    private List<Map<String, Object>> productos;
   
    private Double total;
   
    private LocalDateTime fecha;

    
    public List<Map<String, Object>> getProductos() {
        return productos;
    }

    
    public void setProductos(List<Map<String, Object>> productos) {
        this.productos = productos;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

}
