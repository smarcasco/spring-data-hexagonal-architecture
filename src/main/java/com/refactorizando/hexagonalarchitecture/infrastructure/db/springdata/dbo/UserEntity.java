package com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.dbo;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Adaptador de Salida - Persistencia)</li>
 *   <li><b>Tipo de componente:</b> Entidad de Persistencia / DBO (Database Object / JPA Entity)</li>
 *   <li><b>Dirección / Rol:</b> Secundario / Salida (Driven)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Modela la representación relacional de un usuario en la base de datos usando anotaciones
 * JPA ({@code @Entity}, {@code @Id}). Su separación respecto a la entidad de dominio
 * {@code User} evita contaminar el dominio con anotaciones de ORM o restricciones de esquema SQL.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Uso exclusivo dentro del adaptador de persistencia; se traduce hacia/desde {@code User}
 * mediante {@code UserEntityMapper}. Nunca debe exponerse hacia {@code application} ni {@code domain}.
 * </p>
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class UserEntity {

  @Id
  private Long id;

  private String name;

  private String address;

}
