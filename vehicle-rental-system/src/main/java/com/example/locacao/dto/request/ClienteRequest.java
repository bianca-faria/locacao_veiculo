package com.example.locacao.dto.request;


import com.example.locacao.domain.cliente.TipoPessoa;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ClienteRequest {

  @NotBlank
  private String name;

  @NotBlank
  private String cpfCnpj;

  @NotNull
  private TipoPessoa tipoPessoa;

  @NotBlank
  private String endereco;
}
