package ap1.jhon.silva.rest;

import ap1.jhon.silva.model.product;
import ap1.jhon.silva.service.IProduct;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/v1/api/producto")
@AllArgsConstructor
@NoArgsConstructor
@Tag(name = "Productos", description = "API para gestión de productos")
public class restProduct {

    @Autowired
    private IProduct service;

    @Operation(summary = "Listar todos los productos",
            description = "Retorna todos los productos activos e inactivos")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = product.class)))
    @GetMapping
    public Flux<product> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Buscar producto por ID",
            description = "Retorna un producto según su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto encontrado",
                    content = @Content(schema = @Schema(implementation = product.class))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @GetMapping("/{id}")
    public Mono<product> findById(
            @Parameter(description = "ID del producto", required = true)
            @PathVariable Integer id) {
        return service.findById(id);
    }

    @GetMapping("/nombre/{nombre}")
    public Mono<product> findByNombre(
            @Parameter(description = "Nombre Producto", required = true)
            @PathVariable String nombre) {
        return service.findByNombre(nombre);
    }

    @Operation(summary = "Crear un nuevo producto",
            description = "Guarda un producto nuevo en la base de datos")
    @ApiResponse(responseCode = "200", description = "Producto creado correctamente",
            content = @Content(schema = @Schema(implementation = product.class)))
    @PostMapping("/save")
    public Mono<product> save(
            @Parameter(description = "Datos del producto a crear", required = true)
            @RequestBody product product) {
        return service.save(product);
    }

    @Operation(summary = "Actualizar un producto",
            description = "Actualiza todos los datos de un producto existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente",
                    content = @Content(schema = @Schema(implementation = product.class))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PutMapping("/update")
    public Mono<product> update(
            @Parameter(description = "Datos actualizados del producto", required = true)
            @RequestBody product product) {
        return service.update(product);
    }

    @Operation(summary = "Eliminación lógica de producto",
            description = "Desactiva un producto sin eliminarlo físicamente (activo = false)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto desactivado correctamente",
                    content = @Content(schema = @Schema(implementation = product.class))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PatchMapping("/{id}/eliminadoLogico")
    public Mono<product> eliminarLogicamente(
            @Parameter(description = "ID del producto a desactivar", required = true)
            @PathVariable Integer id) {
        return service.EliminadoLogico(id);
    }
}