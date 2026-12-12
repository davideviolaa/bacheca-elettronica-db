package io.github.davideviola.view;

import io.github.davideviola.model.dto.CategoryCreationRequest;
import io.github.davideviola.model.dto.UserSalesReportRow;

import java.io.IOException;
import java.util.List;

public class GestoreView {

    private GestoreView() {
    }

    public static int showMenu(String username) throws IOException {
        System.out.println("\n==========================================");
        System.out.println("             AREA GESTORE");
        System.out.println("           Gestore: " + username);
        System.out.println("==========================================");
        System.out.println("1. Genera report aggregato vendite per utente");
        System.out.println("2. Inserisci nuova categoria nella gerarchia");
        System.out.println("3. Esci");
        System.out.print("Seleziona un'opzione: ");

        return ConsoleInput.readMenuChoice(3);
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
        String nomeCategoria = ConsoleInput.readRequiredString("Nome della nuova categoria: ");
        System.out.print("Nome categoria padre (lascia vuoto per categoria radice): ");
        String padreInput = ConsoleInput.readLineOrThrowEof();
        String categoriaPadre = padreInput.trim().isEmpty() ? null : padreInput.trim();
        return new CategoryCreationRequest(nomeCategoria, categoriaPadre);
    }

    public static void showMessage(String message) {
        System.out.println("\n[INFO] " + message);
    }

    public static void showError(String error) {
        System.out.println("\n[ERRORE] " + error);
    }
}
