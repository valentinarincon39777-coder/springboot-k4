package com.k4.proyecto_k4.mapper;

import com.k4.proyecto_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_k4.dto.response.ProductoDetalleResponseDto;
import com.k4.proyecto_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_k4.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    //DTO A ENTIDAD (recibe una request y retorna una entidad)************************
    public Producto dtoToEntity(ProductoRequestDto dto)
    {

        if(dto==null) return null;
        Producto p=new Producto();
        p.setNombre(dto.nombre());
        p.setMarca(dto.marca());
        p.setPrecioCompra(dto.precioCompra());
        p.setPrecioVenta(dto.precioVenta());
        p.setStock(dto.stock());
        return p;


    }

    //ENTIDAD A DTO (recibe una entidad y retorna una response)*****************************

    public ProductoResponseDto entityToDto(Producto producto)
    {

        if(producto==null) return null;
        return new ProductoResponseDto(producto.getId(),
                producto.getNombre(), producto.getMarca(),
                producto.getPrecioCompra(), producto.getPrecioVenta(),
                producto.getStock());
    }


    //ENTIDAD A DTO (entidad a un reponse pero para detalle)**************************************

    public ProductoDetalleResponseDto entityToDetalleDto(Producto producto){

        if(producto==null) return null;
        return new ProductoDetalleResponseDto(
                producto.getId(), producto.getNombre(), producto.getMarca(),
                producto.getPrecioVenta()

        );



    }


    //MODIFICAR ENTIDAD DE UN DTO (recibe una entidad y un dto del tipo request con datos nuevos, y modifica la entidad acprde a lo del request)*****************
    public void updateEntityFromDto(ProductoRequestDto dto, Producto p)
    {
        if(dto==null || p==null) return;
        p.setNombre(dto.nombre());
        p.setMarca(dto.marca());
        p.setPrecioCompra(dto.precioCompra());
        p.setPrecioVenta(dto.precioVenta());
        p.setStock(dto.stock());
    }
}
