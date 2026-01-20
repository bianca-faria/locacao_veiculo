package com.example.locacao.domain.veiculo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class Moto extends Veiculo {

    @Column(nullable = false)
    private Integer cilindradas;

    @Column(nullable = false)
    private Boolean possuiBau;

    @Override
    public BigDecimal calcularTotalDiaria(int dias) {
        BigDecimal base = getValorDiaria()
                .multiply(BigDecimal.valueOf(dias));

        //•	Além do valor da diária, deve-se pagar uma taxa adicional de 10% em cima cada cilindrada.
        //•	Exemplo: Diária de uma moto de 150cc é 100 reais. O cliente aluga por sete dias.
        //•	7 * 100  + (150 * 10%) = 715
        BigDecimal taxaAdiciona = BigDecimal.valueOf(cilindradas).multiply(BigDecimal.valueOf(0.10));

        return base.add(taxaAdiciona);
    }
}
