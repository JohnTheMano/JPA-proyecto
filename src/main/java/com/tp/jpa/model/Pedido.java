package com.tp.jpa.model;

import com.tp.jpa.model.enums.Estado;
import com.tp.jpa.model.enums.FormaPago;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Builder
@Getter
@Setter
@ToString(exclude = {"usuario", "detalles"})
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Pedido extends Base implements Calculable {

    private LocalDate fecha;
    private Estado estado;
    private Double total;
    private FormaPago formaPago;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(mappedBy = "pedido",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    @Builder.Default
    private List<DetallePedido> detalles = new ArrayList<>();

    // Metodo para agregar un producto al pedido con una cantidad
    public void addDetallePedido(int cantidad, Producto producto){
        DetallePedido detalle = new DetallePedido();
        detalle.setCantidad(cantidad);
        detalle.setProducto(producto);
        detalle.calcularSubtotal();
        detalles.add(detalle);
    }

    // Metodo para buscar un detalle de pedido por producto
    public DetallePedido findeDetallePedidoByProducto(Producto producto){
        return detalles.stream()
                .filter(d -> d.getProducto().equals(producto))
                .findFirst()
                .orElse(null);
    }

    // Metodo para eliminar un detalle de pedido por producto
    public void deleteDetallePedidoByProducto(Producto producto){
        DetallePedido detalle = findeDetallePedidoByProducto(producto);
        if(detalle != null){
            detalles.remove(detalle);
        }
    }

    @Override
    public void calcularTotal() {
        this.total = detalles.stream()
                .map(DetallePedido::getSubtotal)
                .reduce(0.0, Double::sum);
    }

    public void mostrarProductosDisponibles(){
        detalles.stream()
                .map(DetallePedido::getProducto)
                .filter(Producto::getDisponible)
                .forEach(p -> System.out.println(p.getNombre()));
    }
}