package com.example.locacao.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class AluguelResponse {

  private Long id;
  private Long veiculoId;
  private Long clienteId;
  private LocalDate dataInicio;
  private LocalDate dataFim;
  private Integer dias;
  private BigDecimal totalAluguel;
}
