package io.github.davideviola.model.dto;

public record PrivateMessageRequest(String mittente, String destinatario, int codiceAnnuncio, String testo) {
}