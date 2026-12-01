package com.refactorizando.hexagonalarchitecture.application.repository;

import com.refactorizando.hexagonalarchitecture.domain.User;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Aplicación (Casos de Uso y Puertos)</li>
 *   <li><b>Tipo de componente:</b> Puerto de Salida (Outbound / Driven Port) - Repositorio</li>
 *   <li><b>Dirección / Rol:</b> Salida (del núcleo hacia la infraestructura)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Define el contrato abstracto de persistencia que necesita la capa de aplicación para
 * recuperar y almacenar entidades {@link User}, sin conocer qué tecnología de almacenamiento
 * se utilizará (JPA, MongoDB, memoria, servicio externo, etc.). Aplica el principio de
 * inversión de dependencias (DIP).
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Solo depende de tipos del dominio ({@link User}). Es implementado por un adaptador de salida
 * en la capa de infraestructura (actualmente {@code UserDboRepository}).
 * </p>
 */
public interface UserRepository {

   User findById(Long id);

   User save(User user);

}
