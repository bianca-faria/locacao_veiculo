package com.example.locacao.domain.veiculo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "vehicle", uniqueConstraints = {
    @UniqueConstraint(name = "uk_placa_veiculo", columnNames = "placa")
})
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_veiculo")
public abstract class Veiculo {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String modelo;

  @Column(nullable = false)
  private String marca;

  @Column(nullable = false, length = 7) //VALIDAR QUANTIDADE CARACTERES
  private String placa;

  @Column(nullable = false)
  private BigDecimal valorDiaria;

  public abstract BigDecimal calcularTotalDiaria(int dia);
}
