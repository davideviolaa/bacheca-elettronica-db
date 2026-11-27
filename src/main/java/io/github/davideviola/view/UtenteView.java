package io.github.davideviola.view;

import io.github.davideviola.model.domain.Annuncio;
import io.github.davideviola.model.domain.CommentoPubblico;
import io.github.davideviola.model.dto.AdCreationRequest;
import io.github.davideviola.model.dto.AdSearchRequest;
import io.github.davideviola.model.dto.FollowAdRequest;
import io.github.davideviola.model.dto.MarkAsSoldRequest;
import io.github.davideviola.model.dto.PrivateMessageRequest;
import io.github.davideviola.model.dto.PrivateMessageRow;
import io.github.davideviola.model.dto.PublicCommentRequest;
import io.github.davideviola.model.dto.PublicCommentResult;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class UtenteView {

    private static final BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));

    private UtenteView() {
    }

    public static int showMenu() throws IOException {
        System.out.println("\n==========================================");
        System.out.println("              AREA UTENTE");
        System.out.println("==========================================");
        System.out.println("1. Ricerca annunci attivi per categoria");
        System.out.println("2. Inserisci un nuovo annuncio");
        System.out.println("3. Invia un messaggio privato");
        System.out.println("4. Inserisci un commento pubblico");
        System.out.println("5. Contrassegna un annuncio come venduto");
        System.out.println("6. Segui un annuncio");
        System.out.println("7. Visualizza messaggi privati inviati/ricevuti");
        System.out.println("8. Esci");
        System.out.print("Seleziona un'opzione: ");

        String input = READER.readLine();
        if (input == null) {
            return 8;
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static AdSearchRequest chiediRicercaCategoria() throws IOException {
        System.out.println("\n--- Ricerca Annunci Attivi per Categoria ---");
        String categoria = readRequiredString("Nome categoria: ");
        return new AdSearchRequest(categoria);
    }

    public static void mostraAnnunci(List<Annuncio> annunci) {
        System.out.println("\n--- Annunci Attivi Trovati ---");
        if (annunci == null || annunci.isEmpty()) {
            System.out.println("Nessun annuncio attivo trovato nella categoria selezionata.");
            return;
        }
        for (Annuncio a : annunci) {
            System.out.println("================================================================================");
            System.out.printf("Annuncio #%d | Categoria: %s | Autore: %s%n",
                    a.getCodiceAnnuncio(),
                    a.getCategoria(),
                    a.getAutore());
            System.out.println("Descrizione: " + a.getDescrizione());
            System.out.println("Commenti pubblici:");
            List<CommentoPubblico> commenti = a.getCommenti();
            if (commenti == null || commenti.isEmpty()) {
                System.out.println("  Nessun commento pubblico.");
            } else {
                for (CommentoPubblico c : commenti) {
                    System.out.printf("  - [Commento #%d] %s: %s%n",
                            c.getIdCommento(),
                            c.getAutore(),
                            c.getTesto());
                }
            }
        }
        System.out.println("================================================================================");
    }

    public static AdCreationRequest chiediNuovoAnnuncio(String autore) throws IOException {
        System.out.println("\n--- Inserimento Nuovo Annuncio ---");
        String categoria = readRequiredString("Categoria: ");
        String descrizione = readRequiredString("Descrizione dell'oggetto: ");
        return new AdCreationRequest(autore, categoria, descrizione);
    }

    public static PrivateMessageRequest chiediMessaggioPrivato(String mittente) throws IOException {
        System.out.println("\n--- Invio Messaggio Privato ---");
        int codiceAnnuncio = readInt("Codice annuncio di riferimento: ");
        String destinatario = readRequiredString("Username destinatario: ");
        String testo = readRequiredString("Testo del messaggio: ");
        return new PrivateMessageRequest(mittente, destinatario, codiceAnnuncio, testo);
    }

    public static PublicCommentRequest chiediCommentoPubblico(String autore) throws IOException {
        System.out.println("\n--- Inserimento Commento Pubblico ---");
        int codiceAnnuncio = readInt("Codice annuncio: ");
        String testo = readRequiredString("Testo del commento: ");
        return new PublicCommentRequest(autore, codiceAnnuncio, testo);
    }

    public static void mostraRisultatoCommento(PublicCommentResult result) {
        System.out.println("\n[INFO] Commento pubblico inserito con successo! ID commento: " + result.idCommento());
        List<String> notificati = result.utentiDaNotificare();
        if (notificati != null && !notificati.isEmpty()) {
            System.out.println("[NOTIFICA] Utenti iscritti all'annuncio informati del nuovo commento: "
                    + String.join(", ", notificati));
        }
    }

    public static MarkAsSoldRequest chiediContrassegnaVenduto(String utenteRichiedente) throws IOException {
        System.out.println("\n--- Contrassegna Annuncio come Venduto ---");
        int codiceAnnuncio = readInt("Codice dell'annuncio da contrassegnare come venduto: ");
        return new MarkAsSoldRequest(codiceAnnuncio, utenteRichiedente);
    }

    public static void mostraRisultatoVendita(int codiceAnnuncio, List<String> utentiDaNotificare) {
        System.out.println("\n[INFO] L'annuncio #" + codiceAnnuncio + " e' stato contrassegnato come venduto.");
        if (utentiDaNotificare != null && !utentiDaNotificare.isEmpty()) {
            System.out.println("[NOTIFICA] Utenti iscritti all'annuncio informati della vendita: "
                    + String.join(", ", utentiDaNotificare));
        }
    }

    public static FollowAdRequest chiediSeguiAnnuncio(String utente) throws IOException {
        System.out.println("\n--- Segui Annuncio ---");
        int codiceAnnuncio = readInt("Codice dell'annuncio da seguire: ");
        return new FollowAdRequest(utente, codiceAnnuncio);
    }

    public static void mostraMessaggiPrivati(List<PrivateMessageRow> messaggi) {
        System.out.println("\n--- Messaggi Privati (Inviati e Ricevuti) ---");
        if (messaggi == null || messaggi.isEmpty()) {
            System.out.println("Nessun messaggio privato presente.");
            return;
        }
        for (PrivateMessageRow msg : messaggi) {
            String statoAnnuncio = msg.annuncioVenduto() ? "VENDUTO" : "ATTIVO";
            String interlocutore = "inviato".equalsIgnoreCase(msg.direzione())
                    ? "Destinatario: " + msg.destinatario()
                    : "Mittente: " + msg.mittente();

            System.out.println("================================================================================");
            System.out.printf("Messaggio #%d [%s] | %s | Annuncio #%d (%s)%n",
                    msg.idMessaggio(),
                    msg.direzione().toUpperCase(),
                    interlocutore,
                    msg.codiceAnnuncio(),
                    statoAnnuncio);
            System.out.println("Descrizione annuncio: " + msg.descrizioneAnnuncio());
            System.out.println("Testo: " + msg.testo());
        }
        System.out.println("================================================================================");
    }

    public static void showMessage(String message) {
        System.out.println("\n[INFO] " + message);
    }

    public static void showError(String error) {
        System.out.println("\n[ERRORE] " + error);
    }

    private static String readRequiredString(String prompt) throws IOException {
        while (true) {
            System.out.print(prompt);
            String line = READER.readLine();
            if (line != null && !line.trim().isEmpty()) {
                return line.trim();
            }
            System.out.println("Il campo non puo' essere vuoto. Riprova.");
        }
    }

    private static int readInt(String prompt) throws IOException {
        while (true) {
            String input = readRequiredString(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero intero valido.");
            }
        }
    }
}