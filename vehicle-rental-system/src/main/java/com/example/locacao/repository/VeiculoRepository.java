package com.example.locacao.repository;

import com.example.locacao.domain.veiculo.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
  Optional<Veiculo> findByPlaca(String plate);
}
