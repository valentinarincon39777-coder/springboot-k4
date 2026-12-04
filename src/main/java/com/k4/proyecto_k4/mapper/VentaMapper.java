package com.k4.proyecto_k4.mapper;

import com.k4.proyecto_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_k4.model.Producto;
import com.k4.proyecto_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class VentaMapper {

    //DTO A ENTIDAD************************
    public Venta dtoToEntity(VentaRequestDto dto){
        if (dto==null) return null;

        Venta v=new Venta();
        v.setCliente(dto.cliente());
        v.setTotal(dto.total());
        v.setVueltos(dto.vueltos());
        return v;



    }


    //ENTIDAD A DTO****************************************

    public VentasResponseDto entityToDto(Venta venta)
    {

        if(venta==null) return null;
        return new VentasResponseDto(venta.getId(),
                venta.getTotal(), venta.getCliente(), venta.getVueltos());


    }

    // ACTUALIZAR ENTIDAD

    public void updateEntityFromDto(VentaRequestDto dto, Venta v)
    {
        if (dto==null || v==null) return;
      v.setTotal(dto.total());
      v.setCliente(dto.cliente());
      v.setVueltos(dto.vueltos());




    }








}
