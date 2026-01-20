package com.example.locacao.utils;

import com.example.locacao.domain.cliente.TipoPessoa;
import com.example.locacao.dto.request.ClienteRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidCpfCnpjValidator implements ConstraintValidator<ValidCpfCnpj, ClienteRequest> {

    @Override
    public boolean isValid(ClienteRequest value, ConstraintValidatorContext context) {
        if (value == null) return true;

        String cpfCnpj = CpfCnpjUtils.somenteDigitos(value.getCpfCnpj());
        TipoPessoa tipo = value.getTipoPessoa();

        if (cpfCnpj == null || tipo == null) return false;

        return switch (tipo) {
            case PF -> CpfCnpjUtils.cpfValido(cpfCnpj);
            case PJ -> CpfCnpjUtils.cnpjValido(cpfCnpj);
        };
    }
}
