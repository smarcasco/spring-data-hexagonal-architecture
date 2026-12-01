package com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.repository;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.refactorizando.hexagonalarchitecture.application.repository.UserRepository;
import com.refactorizando.hexagonalarchitecture.domain.User;
import com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.mapper.UserEntityMapper;
import com.refactorizando.hexagonalarchitecture.infrastructure.rest.spring.mapper.UserMapper;

import lombok.RequiredArgsConstructor;


/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Adaptador de Salida - Persistencia)</li>
 *   <li><b>Tipo de componente:</b> Adaptador de Salida / Secundario (Driven Persistence Adapter)</li>
 *   <li><b>Dirección / Rol:</b> Salida (implementa un puerto secundario)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Implementa el puerto de salida {@link UserRepository} definido en la capa de aplicación,
 * conectando el núcleo con la base de datos relacional a través de {@link SpringDataUserRepository}
 * y traduciendo los objetos mediante {@link UserEntityMapper}.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Depende del puerto de salida de {@code application}, de {@link User} ({@code domain}) y
 * de los componentes técnicos de Spring Data JPA. Es intercambiable por cualquier otro adaptador
 * que implemente {@link UserRepository}.
 * </p>
 */
@RequiredArgsConstructor
@Service
public class UserDboRepository implements UserRepository {

  private final SpringDataUserRepository userRepository;

  private final UserEntityMapper userMapper;

  @Override
  public User findById(Long id) {
    return userMapper.toDomain(userRepository.findById(id).orElseThrow());
  }

  @Override
  public User save(User user) {

    return userMapper.toDomain(userRepository.save(userMapper.toDbo(user)));

  }
}
