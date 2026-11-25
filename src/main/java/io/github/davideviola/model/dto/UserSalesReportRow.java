package io.github.davideviola.model.dto;

import java.math.BigDecimal;

public record UserSalesReportRow(
        String username,
        String nome,
        String cognome,
        int annunciTotali,
        int annunciVenduti,
        BigDecimal percentualeVenduti
) {
}