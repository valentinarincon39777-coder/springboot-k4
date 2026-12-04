package com.k4.proyecto_k4.controller;

import com.k4.proyecto_k4.dto.request.ActualizarNombreProductoDto;
import com.k4.proyecto_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_k4.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/producto")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(
            @Valid @RequestBody ProductoRequestDto dto,
            @PathVariable Long id) {

        return ResponseEntity.ok()
                .body(productoService.actualizar(dto, id));
    }

    @Operation(
            summary="crear nuevo producto",
            description = "crea un nuevo producto"


    )

    @ApiResponses(
            value= {
                    @ApiResponse(responseCode="201", description="PRODUCTO CREADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVALIDOS, REVISA EL @VALID(DTO)"),
                    @ApiResponse(responseCode = "400", description = "ERROR INTERNO DEL SERVIDOR, CONTACTA AL TÉCNICO"),

            }

    )


    @PostMapping
    public ResponseEntity<ProductoResponseDto> crear(
            @Valid @RequestBody ProductoRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoService.guardar(dto));
    }


    @Operation(summary = "Listar productos",
            description = "Obtiene todos los productos registrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Productos obtenidos correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> listar() {

        return ResponseEntity.ok(productoService.listar());
    }


    @Operation(summary = "Buscar producto por ID",
            description = "Obtiene un producto mediante su identificador")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> buscarId(
            @PathVariable Long id) {

        return ResponseEntity.ok(productoService.buscarId(id));
    }

    @Operation(summary = "Eliminar producto",
            description = "Elimina un producto mediante su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado correctamente"),
            @ApiResponse(responseCode = "400", description = "No se puede eliminar el producto"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        productoService.eliminar(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Operation(summary = "Actualizar nombre del producto",
            description = "Modifica solamente el nombre de un producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Nombre actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Nombre invalido"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @PatchMapping("/{id}/nombre")
    public ResponseEntity<ProductoResponseDto> actualizarSoloNombre(
            @PathVariable Long id,
            @RequestBody @Valid  ActualizarNombreProductoDto dto) {

        return ResponseEntity.ok(
                productoService.actualizarNombre(id, dto.nombre()));
    }



    //USANDO REQUEST PARAMS
    // EJEMPLO DE COMO SERIA LA URL DE LA API: http://localhost/api/producto/precioCompra?precio=90000

    @Operation(summary = "Filtrar productos",
            description = "Busca productos por nombre, precio de venta y marca")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })


    @GetMapping("/precioCompra")
    public ResponseEntity<List<ProductoResponseDto>> buscarPrecioCompraMayorQue(@RequestParam BigDecimal precio) {
        return ResponseEntity.ok(productoService.filtrarPrecioCompraMayorQue(precio));
    }

    @Operation(summary = "Filtrar productos",
            description = "Busca productos por nombre, precio de venta y marca")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    //http://localhost/api/producto/filtroVariado?nombre=Laptop&precioVenta=97000&marca=hp
    @GetMapping("/filtroVariado")
    public ResponseEntity<List<ProductoResponseDto>> buscarNombrePrecioVentaMarca(
            @RequestParam String nombre,
            @RequestParam BigDecimal precioVenta,
            @RequestParam String marca) {

        return ResponseEntity.ok(productoService.filtrarNombrePrecioVentaMarca(nombre, precioVenta, marca));
    }









}