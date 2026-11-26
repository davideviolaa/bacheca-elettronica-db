package io.github.davideviola.view;

import io.github.davideviola.model.domain.Annuncio;
import io.github.davideviola.model.domain.CommentoPubblico;
import io.github.davideviola.model.dto.AdSearchRequest;
import io.github.davideviola.model.dto.CategoryCreationRequest;
import io.github.davideviola.model.dto.UserSalesReportRow;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class GestoreView {

    private static final BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));

    private GestoreView() {
    }

    public static int showMenu() throws IOException {
        System.out.println("\n==========================================");
        System.out.println("             AREA GESTORE");
        System.out.println("==========================================");
        System.out.println("1. Genera report aggregato vendite per utente");
        System.out.println("2. Inserisci nuova categoria nella gerarchia");
        System.out.println("3. Ricerca annunci attivi per categoria");
        System.out.println("4. Esci");
        System.out.print("Seleziona un'opzione: ");

        String input = READER.readLine();
        if (input == null) {
            return 4;
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void mostraReportVendite(List<UserSalesReportRow> report) {
        System.out.println("\n--- Report Aggregato Vendite per Utente ---");
        if (report == null || report.isEmpty()) {
            System.out.println("Nessun utente registrato nel sistema.");
            return;
        }
        System.out.printf("%-18s | %-15s | %-15s | %-14s | %-15s | %s%n",
                "USERNAME", "NOME", "COGNOME", "ANNUNCI TOTALI", "ANNUNCI VENDUTI", "% VENDUTI");
        System.out.println("----------------------------------------------------------------------------------------------------");
        for (UserSalesReportRow row : report) {
            System.out.printf("%-18s | %-15s | %-15s | %-14d | %-15d | %s%%%n",
                    row.username(),
                    row.nome(),
                    row.cognome(),
                    row.annunciTotali(),
                    row.annunciVenduti(),
                    row.percentualeVenduti());
        }
    }

    public static CategoryCreationRequest chiediNuovaCategoria() throws IOException {
        System.out.println("\n--- Inserimento Nuova Categoria ---");
        String nomeCategoria = readRequiredString("Nome della nuova categoria: ");
        System.out.print("Nome categoria padre (lascia vuoto per categoria radice): ");
        String padreInput = READER.readLine();
        String categoriaPadre = (padreInput == null || padreInput.trim().isEmpty()) ? null : padreInput.trim();
        return new CategoryCreationRequest(nomeCategoria, categoriaPadre);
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
}