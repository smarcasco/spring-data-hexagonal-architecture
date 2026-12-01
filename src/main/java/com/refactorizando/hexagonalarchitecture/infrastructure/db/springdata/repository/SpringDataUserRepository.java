package com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.dbo.UserEntity;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Adaptador de Salida - Persistencia)</li>
 *   <li><b>Tipo de componente:</b> Repositorio Tecnológico (Spring Data JPA Repository)</li>
 *   <li><b>Dirección / Rol:</b> Secundario / Salida (Driven)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Proporciona el acceso técnico directo a la base de datos mediante {@link JpaRepository}
 * operando sobre {@link UserEntity}. Es un detalle de implementación que queda encapsulado
 * detrás del adaptador {@code UserDboRepository}.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Solo debe ser utilizado internamente por el adaptador de persistencia y nunca inyectado
 * directamente en la capa de aplicación o de dominio.
 * </p>
 */
@Repository
public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {

}
