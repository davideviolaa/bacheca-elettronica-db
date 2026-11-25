package io.github.davideviola.model.dto;

import io.github.davideviola.model.domain.TipoRecapito;

public record RecapitoItem(TipoRecapito tipo, String valore) {
}