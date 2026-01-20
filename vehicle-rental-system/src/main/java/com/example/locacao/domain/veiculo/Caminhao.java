package com.example.locacao.domain.veiculo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class Caminhao extends Veiculo {

    @Column(nullable = false)
    private Integer capacidadeCarga;

    @Column(nullable = false)
    private Integer eixos;

    @Override
    public BigDecimal calcularTotalDiaria(int dias) {
        //•	Para cada eixo, valor adicional de 20 reais.
        BigDecimal adicionalPorEixo = BigDecimal.valueOf(eixos).multiply(BigDecimal.valueOf(20));

        BigDecimal valorPorDia = getValorDiaria().add(adicionalPorEixo);
        return valorPorDia.multiply(BigDecimal.valueOf(dias));
    }
}
