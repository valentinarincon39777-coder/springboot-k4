package com.k4.proyecto_k4.mapper;

import com.k4.proyecto_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_k4.dto.response.ProductoDetalleResponseDto;
import com.k4.proyecto_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_k4.model.DetalleVenta;
import com.k4.proyecto_k4.model.Producto;
import com.k4.proyecto_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class DetalleVentaMapper {

    //ENTIDAD A DTO**************************************+
    public DetalleVentaResponseDto entityToDto(DetalleVenta detalleVenta,
                                               ProductoDetalleResponseDto productoDto,
                                               VentasResponseDto ventaDto){


        return new DetalleVentaResponseDto(
                detalleVenta.getId(),
            detalleVenta.getCantidad(), detalleVenta.getSubtotal(),
            productoDto, ventaDto


        );
    }


    public void updateEntityFromDto(
            DetalleVenta detalleVenta, DetalleVentaRequestDto dto, Producto producto,
            Venta venta
    ){
        detalleVenta.setCantidad((dto.cantidad()));
        detalleVenta.setVenta(venta);
        detalleVenta.setProducto(producto);
        detalleVenta.setSubtotal(dto.subtotal());

    }

    public DetalleVenta dtoToEntity(DetalleVentaRequestDto dto,
                                  Producto producto, Venta venta)
    {
        DetalleVenta detalleVenta = new DetalleVenta();
        detalleVenta.setCantidad(dto.cantidad());
        detalleVenta.setProducto(producto);
        detalleVenta.setVenta(venta);
        detalleVenta.setSubtotal(dto.subtotal());
        return detalleVenta;

    }








}
