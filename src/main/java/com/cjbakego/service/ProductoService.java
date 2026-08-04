package com.cjbakego.service;

import com.cjbakego.model.Producto;
import com.cjbakego.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio encargado de gestionar la lógica de negocio para la entidad Producto.
 * Intermedia entre el controlador y el repositorio de datos.
 * 
 * @author Andrés Parra
 */
@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    /**
     * Obtiene la lista completa de productos registrados en la base de datos.
     * 
     * @return Lista de objetos Producto.
     */
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    /**
     * Busca un producto específico por su ID.
     * 
     * @param id Identificador único del producto.
     * @return Objeto Optional con el Producto si existe.
     */
    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    /**
     * Guarda un nuevo producto o actualiza uno existente.
     * 
     * @param producto Entidad a guardar.
     * @return Producto guardado.
     */
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * Elimina un producto de la base de datos por su ID.
     * 
     * @param id Identificador del producto a eliminar.
     */
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}
