package com.example.locacao.dto.response;

import com.example.locacao.domain.cliente.TipoPessoa;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteResponse {
  private Long id;
  private String nome;
  private String cpfCnpj;
  private TipoPessoa tipoPessoa;
  private String endereco;
}
