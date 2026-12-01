package com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Adaptador de Salida - Persistencia)</li>
 *   <li><b>Tipo de componente:</b> Configuración Tecnológica de Persistencia (Spring Data JPA)</li>
 *   <li><b>Dirección / Rol:</b> Secundario / Salida (Driven)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Centraliza la configuración específica de Spring Data JPA (escaneo de repositorios JPA,
 * entidades DBO, auditoría y propiedades de datasource). Aísla todos los detalles de
 * configuración de base de datos dentro del paquete {@code infrastructure.db.springdata}.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Solo pertenece y apunta a componentes de infraestructura de persistencia; si se cambiara
 * JPA por otra base de datos (ej. MongoDB), este fichero se reemplazaría sin afectar al núcleo.
 * </p>
 */
@Configuration
@EnableJpaRepositories(
    basePackages = "com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.repository")
@ConfigurationProperties("spring.datasource")
@Slf4j
@NoArgsConstructor
@Getter
@Setter
@EnableJpaAuditing
@EntityScan(basePackages = "com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.dbo")
public class SpringDataConfig {


}
