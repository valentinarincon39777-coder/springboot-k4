package com.k4.proyecto_k4.repository;

import com.k4.proyecto_k4.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface  VentaRepository extends JpaRepository <Venta, Long> {

    //esto ya genera CRUD basico de Venta, cuanque la interfaz parezca vacia, puedes
    //usar save(), findAll(), findById(), deleteById(), existsById()
    // y todos los demás métodos heredados
    //no neceistas volver a declararlos

    List<Venta> findByCliente(Long cliente);

    List<Venta> findByTotalGreaterThan(BigDecimal total);

    List<Venta> findByTotalBetween(
            BigDecimal total1, BigDecimal total2);

    Long countByCliente(Long cliente);

    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venta v")
    BigDecimal sumarTotalVentas();

}
