package com.refactorizando.hexagonalarchitecture.infrastructure.rest.spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Adaptador de Entrada - REST)</li>
 *   <li><b>Tipo de componente:</b> DTO (Data Transfer Object) de API HTTP</li>
 *   <li><b>Dirección / Rol:</b> Primario / Entrada (Driving)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Define el contrato de datos (payload JSON de petición y respuesta) expuesto por el API REST.
 * Desacopla la representación externa consumida por clientes HTTP del modelo interno de
 * dominio {@code User}, permitiendo versionar o validar el API sin alterar el negocio.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Pertenece exclusivamente al adaptador REST; nunca debe pasar hacia la capa de aplicación
 * ni de dominio sin ser convertido antes mediante {@code UserMapper}.
 * </p>
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

  private Long id;

  private String name;

  private String address;

}
