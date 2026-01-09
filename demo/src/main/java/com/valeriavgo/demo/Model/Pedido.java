package com.valeriavgo.demo.Model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * Entidad que representa un pedido dentro del sistema.
 * Contiene la información básica almacenada en la base de datos.
 */
@Document(collection = "pedidos")
public class Pedido {

    @Field(name = "Productos")
    private List<Map<String, Object>> productos;
    @Field(name = "Total")
    private Double total;
    @Field(name = "Fecha_pedido")
    private LocalDateTime fecha;

    public Pedido() {
    }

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
