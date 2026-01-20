package com.example.locacao.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CarroRequest {

    @NotBlank
    private String modelo;

    @NotBlank
    private String marca;

    @NotBlank
    @Size(max = 7)
    private String placa;

    @NotNull
    @DecimalMin(value = "0.01", inclusive = true)
    private BigDecimal valorDiaria;

    @NotNull
    private Integer capacidadePassageiros;

    @NotNull
    private Boolean arCondicionado;
}
