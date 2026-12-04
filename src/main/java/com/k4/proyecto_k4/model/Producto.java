package com.k4.proyecto_k4.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Entity
//Representación de la entidad persistente.
@Table(name="producto")


//genre getters, setters, un cosntructor vacio y uno con tooodos los atributos
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//Es prácticamente una clase de Java convencional como las que hacías anteriormente, pero ahora tiene anotaciones que permiten que JPA y Lombok trabajen con ella.
//Lombok no es Spring Boot. Es una biblioteca adicional que estás utilizando para ahorrarte código repetitivo.

public class Producto {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=50)
     private String nombre;

    @Column(nullable=false, length=50)
    private String marca;

    @Column(nullable=false, name="precio_compra")
    private BigDecimal precioCompra;

    @Column(nullable=false, name="precio_venta")
    private BigDecimal precioVenta;

    @Column(nullable=false)
    private Integer stock;





}
