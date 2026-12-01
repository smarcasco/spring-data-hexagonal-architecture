package com.refactorizando.hexagonalarchitecture.domain;


/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Dominio (Núcleo / Core)</li>
 *   <li><b>Tipo de componente:</b> Entidad de Dominio (Domain Entity)</li>
 *   <li><b>Dirección / Rol:</b> Núcleo del negocio</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Representa el concepto central de negocio {@code User} junto con su identidad y estado.
 * Es el modelo canónico sobre el que operan los casos de uso y las reglas de negocio,
 * completamente independiente de frameworks (Spring, JPA) o formatos de transporte (JSON/DTO).
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * No debe depender de ninguna otra capa ({@code application} ni {@code infrastructure}) ni
 * contener anotaciones de persistencia o serialización.
 * </p>
 */
public class User {

  private Long id;

  private String name;

  private String address;
}
