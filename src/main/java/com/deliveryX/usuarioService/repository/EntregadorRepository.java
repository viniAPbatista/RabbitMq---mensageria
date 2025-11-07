package com.deliveryX.usuarioService.repository;

import com.deliveryX.usuarioService.model.Entregador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EntregadorRepository extends JpaRepository<Entregador, UUID> {

    Optional<Entregador> findByCpf(String cpf);
}
