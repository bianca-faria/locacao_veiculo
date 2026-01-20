package com.example.locacao.utils;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidCpfCnpjValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCpfCnpj {

    String message() default "CPF/CNPJ inválido para o tipo de pessoa informado";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
