package com.example.locacao.domain.veiculo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class Carro extends Veiculo {

    @Column(nullable = false)
    private Integer capacidadePassageiros;

    @Column(nullable = false)
    private Boolean arCondicionado;

    @Override
    public BigDecimal calcularTotalDiaria(int dias) {
        BigDecimal valorPorDia = getValorDiaria();

        //caso tenha ar-condicionado, há uma tarifa de 50 reais a mais
        if (Boolean.TRUE.equals(arCondicionado)) {
            valorPorDia = valorPorDia.add(BigDecimal.valueOf(50));
        }

        return valorPorDia.multiply(BigDecimal.valueOf(dias));
    }
}
