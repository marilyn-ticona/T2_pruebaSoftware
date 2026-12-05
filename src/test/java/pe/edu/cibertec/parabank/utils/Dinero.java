package pe.edu.cibertec.parabank.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Utilidades para trabajar con los montos que muestra ParaBank.
 * ParaBank muestra los importes con el formato "$0.00" (sin separador de miles).
 */
public final class Dinero {

    public static String formatear(String monto) {
        return formatear(parsear(monto));
    }

    public static String formatear(BigDecimal monto) {
        return "$" + monto.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    public static BigDecimal parsear(String montoConFormato) {
        String limpio = montoConFormato.replace("$", "").replace(",", "").trim();
        return new BigDecimal(limpio);
    }

    public static String sumar(String saldoConFormato, String monto) {
        return formatear(parsear(saldoConFormato).add(parsear(monto)));
    }

    private Dinero() {
    }
}
