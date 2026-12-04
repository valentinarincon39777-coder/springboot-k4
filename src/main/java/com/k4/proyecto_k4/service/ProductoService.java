package com.k4.proyecto_k4.service;

import com.k4.proyecto_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_k4.dto.response.ProductoResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface ProductoService {

    ProductoResponseDto guardar(ProductoRequestDto dto);
    ProductoResponseDto actualizar(ProductoRequestDto dto, Long id);
    List<ProductoResponseDto> listar();
    ProductoResponseDto buscarId(Long id);

    void eliminar(Long id);

    //funciones que haran uso del contrato en el repository

    //Las funciones que harán uso del contrato en el repository
    List<ProductoResponseDto> filtrarPrecioCompraMayorQue(BigDecimal precio);
    List<ProductoResponseDto> filtrarNombrePrecioVentaMarca(String nombre, BigDecimal precio, String marca);
    ProductoResponseDto actualizarNombre(Long id, String nuevoNombre);

}
