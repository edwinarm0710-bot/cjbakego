package com.cjbakego.controller;

import com.cjbakego.model.Producto;
import com.cjbakego.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST que expone los endpoints para la gestión de Productos.
 * Permite realizar operaciones CRUD a través de peticiones HTTP.
 * 
 * @author Andrés Parra
 */
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    /**
     * Endpoint para listar todos los productos.
     * GET /api/productos
     * 
     * @return Lista de productos en formato JSON.
     */
    @GetMapping
    public List<Producto> listarTodos() {
        return productoService.obtenerTodos();
    }

    /**
     * Endpoint para obtener un producto por su ID.
     * GET /api/productos/{id}
     * 
     * @param id Identificador del producto.
     * @return Producto encontrado o estado 404 Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return productoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para crear un nuevo producto.
     * POST /api/productos
     * 
     * @param producto Datos del producto a registrar.
     * @return Producto registrado.
     */
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoService.guardar(producto);
    }

    /**
     * Endpoint para actualizar un producto existente.
     * PUT /api/productos/{id}
     * 
     * @param id Identificador del producto.
     * @param productoDetalles Nuevos datos del producto.
     * @return Producto actualizado o 404 Not Found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto productoDetalles) {
        return productoService.obtenerPorId(id).map(producto -> {
            producto.setNombre(productoDetalles.getNombre());
            producto.setPrecio(productoDetalles.getPrecio());
            producto.setCantidad(productoDetalles.getCantidad());
            Producto productoActualizado = productoService.guardar(producto);
            return ResponseEntity.ok(productoActualizado);
        }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para eliminar un producto por ID.
     * DELETE /api/productos/{id}
     * 
     * @param id Identificador del producto.
     * @return Respuesta sin contenido (204 No Content) o 404 Not Found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (productoService.obtenerPorId(id).isPresent()) {
            productoService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}