/**
 * Justificación de selección del Framework:
 * Se selecciona Spring Boot (Java) por ser un framework robusto, escalable y con amplio 
 * soporte empresarial para aplicaciones web y REST APIs. Ofrece integración nativa con 
 * JPA/Hibernate para el manejo simplificado de bases de datos relacionales como MySQL, 
 * facilitando una arquitectura por capas bien estructurada y mantenible.
 */
package com.cjbakego.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa la tabla 'productos' en la base de datos MySQL.
 * Define la estructura de los datos para el inventario de CJBakeGo.
 * 
 * @author Andrés Parra
 */
@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    /**
     * Identificador único autoincrementable de la entidad.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del producto o producto de repostería.
     */
    private String nombre;

    /**
     * Precio unitario del producto.
     */
    private Double precio;

    /**
     * Cantidad disponible en stock.
     */
    private Integer cantidad;
}