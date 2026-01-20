package com.example.locacao.domain.cliente;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cliente")
public class Cliente {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String nome;

  @Column(nullable = false, length = 18)
  private String cpfCnpj;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 2)
  private TipoPessoa tipoPessoa;

  @Column(nullable = false)
  private String endereco;
}
