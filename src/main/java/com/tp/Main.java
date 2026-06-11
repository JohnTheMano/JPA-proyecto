package com.tp;

import com.tp.jpa.model.*;
import com.tp.jpa.model.enums.Estado;
import com.tp.jpa.model.enums.FormaPago;
import com.tp.jpa.model.enums.Rol;
import jakarta.persistence.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("miUnidad");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        // ---- Crear Usuarios ----
        Usuario u1 = Usuario.builder()
                .nombre("Candelaria")
                .apellido("Fernández")
                .mail("candela.fer@mail.com")
                .celular("3411122334")
                .contraseña("contraseña1")
                .rol(Rol.ADMIN)
                .build();

        Usuario u2 = Usuario.builder()
                .nombre("Santiago")
                .apellido("García")
                .mail("santi.garcia@mail.com")
                .celular("3414433221")
                .contraseña("contraseña2")
                .rol(Rol.USUARIO)
                .build();

        em.persist(u1);
        em.persist(u2);

        // ---- Crear Categorías ----
        Categoria c1 = Categoria.builder().nombre("Electrónica").description("Gadgets y dispositivos").build();
        Categoria c2 = Categoria.builder().nombre("Hogar").description("Todo para la casa").build();
        Categoria c3 = Categoria.builder().nombre("Deportes").description("Equipamiento deportivo").build();

        em.persist(c1);
        em.persist(c2);
        em.persist(c3);

        // ---- Crear Productos ----
        Producto p1 = Producto.builder().nombre("Mate Digital").precio(2499.0).descripcion("Con temperatura regulable").stock(20).disponible(true).categoria(c1).build();
        Producto p2 = Producto.builder().nombre("Sillón Reposera").precio(15999.0).descripcion("Reclinable con porta vasos").stock(10).disponible(true).categoria(c2).build();
        Producto p3 = Producto.builder().nombre("Pelota de Básquet").precio(3499.0).descripcion("Oficial, tamaño 7").stock(50).disponible(true).categoria(c3).build();
        Producto p4 = Producto.builder().nombre("Auriculares Tango").precio(7999.0).descripcion("Bluetooth con cancelación de ruido").stock(15).disponible(true).categoria(c1).build();
        Producto p5 = Producto.builder().nombre("Juego de Copas Malbec").precio(2999.0).descripcion("Set de 6 copas de vidrio").stock(25).disponible(true).categoria(c2).build();
        Producto p6 = Producto.builder().nombre("Cinta de Correr").precio(55999.0).descripcion("Motor 2 HP, inclinación ajustable").stock(5).disponible(true).categoria(c3).build();
        Producto p7 = Producto.builder().nombre("Smartwatch Pampas").precio(19999.0).descripcion("Monitor cardíaco y pasos").stock(18).disponible(true).categoria(c1).build();
        Producto p8 = Producto.builder().nombre("Juego de Ollas Gauchitas").precio(6999.0).descripcion("Acero inoxidable, 5 piezas").stock(30).disponible(true).categoria(c2).build();
        Producto p9 = Producto.builder().nombre("Cuerda de Saltar Federal").precio(999.0).descripcion("Longitud ajustable").stock(100).disponible(true).categoria(c3).build();
        Producto p10 = Producto.builder().nombre("Monitor 27'' Pampino").precio(42999.0).descripcion("2K, 75Hz, HDR").stock(12).disponible(true).categoria(c1).build();

        em.persist(p1); em.persist(p2); em.persist(p3); em.persist(p4); em.persist(p5);
        em.persist(p6); em.persist(p7); em.persist(p8); em.persist(p9); em.persist(p10);

        // ---- Crear Pedidos ----
        Pedido ped1 = Pedido.builder()
                .usuario(u1)
                .fecha(LocalDate.now())
                .estado(Estado.PENDIENTE)
                .formaPago(FormaPago.TARJETA)
                .build();

        ped1.addDetallePedido(1, p1);
        ped1.addDetallePedido(2, p4);
        ped1.calcularTotal();

        Pedido ped2 = Pedido.builder()
                .usuario(u2)
                .fecha(LocalDate.now())
                .estado(Estado.PENDIENTE)
                .formaPago(FormaPago.EFECTIVO)
                .build();

        ped2.addDetallePedido(3, p3);
        ped2.addDetallePedido(1, p6);
        ped2.calcularTotal();

        Pedido ped3 = Pedido.builder()
                .usuario(u1)
                .fecha(LocalDate.now())
                .estado(Estado.PENDIENTE)
                .formaPago(FormaPago.TRANSFERENCIA)
                .build();

        ped3.addDetallePedido(2, p7);
        ped3.addDetallePedido(1, p10);
        ped3.calcularTotal();

        em.persist(ped1);
        em.persist(ped2);
        em.persist(ped3);

        // ---- Actualizar 2 productos ----
        p2.setPrecio(14999.0);
        p5.setStock(20);

        em.merge(p2);
        em.merge(p5);

        // ---- Buscar Usuario por ID ----
        Usuario buscadoId = em.find(Usuario.class, u1.getId());
        System.out.println("Usuario por ID: " + buscadoId);

        // ---- Buscar Usuario por mail ----
        Usuario buscadoMail = em.createQuery(
                        "SELECT u FROM Usuario u WHERE u.mail = :mail", Usuario.class)
                .setParameter("mail", "santi.garcia@mail.com")
                .getSingleResult();
        System.out.println("Usuario por mail: " + buscadoMail);

        // ---- Borrar 1 producto ----
        Producto eliminar = em.find(Producto.class, p9.getId());
        if (eliminar != null) {
            em.remove(eliminar);
        }

        tx.commit();
        em.close();
        emf.close();
    }
}