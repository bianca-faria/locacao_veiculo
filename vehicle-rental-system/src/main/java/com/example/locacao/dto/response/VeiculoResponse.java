package com.example.locacao.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class VeiculoResponse {

    private Long id;
    private String tipo;
    private String modelo;
    private String marca;
    private String placa;
    private BigDecimal valorDiaria;


    private Integer capacidadePassageiros;
    private Boolean arCondicionado;


    private Integer cilindradas;
    private Boolean possuiBau;


    private Integer capacidadeCarga;
    private Integer eixos;
}
