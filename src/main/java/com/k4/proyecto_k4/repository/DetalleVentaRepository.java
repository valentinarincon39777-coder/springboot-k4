package com.k4.proyecto_k4.repository;

import com.k4.proyecto_k4.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface DetalleVentaRepository  extends JpaRepository<DetalleVenta, Long> {

    boolean existsByProductoId(Long id);
    boolean existsByVentaId(Long id);


    /*
    Otra forma de escribiir
    boolean existsByProducto_Id(Long id);
    boolean existsByVenta_Id(Long id);
    */
}
