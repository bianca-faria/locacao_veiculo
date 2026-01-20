package com.example.locacao.domain.aluguel;

import com.example.locacao.domain.cliente.Cliente;
import com.example.locacao.domain.veiculo.Veiculo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "aluguel")
public class Aluguel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  private Veiculo veiculo;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  private Cliente cliente;

  @Column(nullable = false)
  private LocalDate dataInicio;

  @Column(nullable = false)
  private LocalDate dataFim;

  @Column(nullable = false, precision = 19, scale = 2)
  private BigDecimal totalDiaria;
}
