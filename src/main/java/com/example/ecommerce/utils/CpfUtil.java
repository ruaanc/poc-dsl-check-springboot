package com.example.ecommerce.utils;

import com.example.ecommerce.annotation.Check;

public class CpfUtil {

    @Check(validation = "check-expect %s '123.456.789-01'", args = {"12345678901"})
    public static String formatCPF(String cpf) {
        if (cpf == null) return null;

        cpf = cpf.replaceAll("\\D", "");

        if (cpf.length() != 11) return cpf;

        return cpf.substring(0, 3) + "." +
                cpf.substring(3, 6) + "." +
                cpf.substring(6, 9) + "-" +
                cpf.substring(9);
    }

    @Check(validation = "check-expect %s '***.***.789-01'", args = {"123.456.789-01"})
//    @Check(validation = "check-expect %s '***.**6.789-01'", args = {"123.456.789-01"})
    public static String maskCPF(String cpf) {
        if (cpf == null) return null;

        cpf = cpf.replaceAll("\\D", "");

        if (cpf.length() != 11) return cpf;

        return "***.***." + cpf.substring(6, 9) + "-" + cpf.substring(9);
    }
}
