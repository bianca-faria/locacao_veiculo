package com.example.locacao.utils;

public final class CpfCnpjUtils {

    private CpfCnpjUtils() {}

    public static String somenteDigitos(String valor) {
        return valor == null ? null : valor.replaceAll("\\D", "");
    }

    public static boolean cpfValido(String cpf) {
        if (cpf == null || cpf.length() != 11) return false;
        if (cpf.chars().distinct().count() == 1) return false;

        int d1 = calcularDigitoCpf(cpf, 9, 10);
        int d2 = calcularDigitoCpf(cpf, 10, 11);

        return d1 == Character.getNumericValue(cpf.charAt(9))
                && d2 == Character.getNumericValue(cpf.charAt(10));
    }

    private static int calcularDigitoCpf(String cpf, int tamanho, int pesoInicial) {
        int soma = 0;
        int peso = pesoInicial;
        for (int i = 0; i < tamanho; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * peso--;
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : (11 - resto);
    }

    public static boolean cnpjValido(String cnpj) {
        if (cnpj == null || cnpj.length() != 14) return false;
        if (cnpj.chars().distinct().count() == 1) return false;

        int d1 = calcularDigitoCnpj(cnpj, 12);
        int d2 = calcularDigitoCnpj(cnpj, 13);

        return d1 == Character.getNumericValue(cnpj.charAt(12))
                && d2 == Character.getNumericValue(cnpj.charAt(13));
    }

    private static int calcularDigitoCnpj(String cnpj, int tamanho) {
        int[] pesos = (tamanho == 12)
                ? new int[]{5,4,3,2,9,8,7,6,5,4,3,2}
                : new int[]{6,5,4,3,2,9,8,7,6,5,4,3,2};

        int soma = 0;
        for (int i = 0; i < tamanho; i++) {
            soma += Character.getNumericValue(cnpj.charAt(i)) * pesos[i];
        }

        int resto = soma % 11;
        return (resto < 2) ? 0 : (11 - resto);
    }
}
