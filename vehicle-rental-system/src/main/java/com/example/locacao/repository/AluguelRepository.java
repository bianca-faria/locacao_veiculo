package com.example.locacao.repository;

import com.example.locacao.domain.aluguel.Aluguel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface AluguelRepository extends JpaRepository<Aluguel, Long> {

    boolean existePorVeiculoIdEDataInicioMenorQueEDataFimMaiorQue(
            Long veiculoId,
            LocalDate dataInicio,
            LocalDate dataFim
    );
}

