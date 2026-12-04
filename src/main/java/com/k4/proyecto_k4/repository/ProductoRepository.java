package com.k4.proyecto_k4.repository;

import com.k4.proyecto_k4.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

//NO tienes un paquete repository.impl.
//
//Spring Data se encarga de proporcionarte las implementaciones necesarias para las operaciones estándar y las consultas que sabe interpretar.

public interface ProductoRepository  extends JpaRepository<Producto, Long> {

    List<Producto> findByPrecioCompraGreaterThan(BigDecimal valor);

    List<Producto> findByNombreAndPrecioVentaGreaterThanAndMarcaIgnoreCase(String nombre, BigDecimal precio, String marca);

    Long countByMarca(String nombre);
    @Query("SELECT p FROM Producto p where p.precioVenta= :precio")
    List<Producto> buscarPrecioVenta(@Param("precio") BigDecimal precio);

    List<Producto> findByPrecioVentaBetween(BigDecimal precio1, BigDecimal precio2);

}
