package io.github.davideviola.model.dto;

public record PrivateMessageRow(
        int idMessaggio,
        String direzione,
        String mittente,
        String destinatario,
        String testo,
        int codiceAnnuncio,
        String descrizioneAnnuncio,
        boolean annuncioVenduto
) {
}