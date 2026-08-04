package com.cjbakego.repository;

import com.cjbakego.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfaz de Repositorio para la entidad Producto.
 * Extiende de JpaRepository para obtener operaciones CRUD completas sobre la base de datos.
 * 
 * @author Andrés Parra
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Hereda automáticamente métodos como save(), findAll(), findById(), deleteById(), etc.
}