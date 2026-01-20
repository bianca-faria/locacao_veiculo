package com.example.locacao.repository;

import com.example.locacao.domain.cliente.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
  Optional<Cliente> findByCpfCnpj(String cpfCnpj);
}
