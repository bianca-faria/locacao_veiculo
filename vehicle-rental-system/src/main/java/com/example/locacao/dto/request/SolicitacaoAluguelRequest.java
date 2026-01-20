package com.example.locacao.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class SolicitacaoAluguelRequest {

  @NotNull
  private Long veiculoId;

  @NotNull
  private Long clienteId;

  @NotNull
  @FutureOrPresent
  private LocalDate dataInicio;

  @NotNull
  private LocalDate dataFim;
}
