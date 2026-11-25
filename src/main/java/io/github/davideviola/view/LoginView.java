package io.github.davideviola.view;

import io.github.davideviola.model.domain.TipoRecapito;
import io.github.davideviola.model.dto.LoginRequest;
import io.github.davideviola.model.dto.RecapitoItem;
import io.github.davideviola.model.dto.UserRegistrationRequest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class LoginView {

    private static final BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));

    private LoginView() {
    }

    public static int showMenu() throws IOException {
        System.out.println("\n==========================================");
        System.out.println("     BACHECA ELETTRONICA DI ANNUNCI");
        System.out.println("==========================================");
        System.out.println("1. Login");
        System.out.println("2. Registrazione nuovo utente");
        System.out.println("3. Esci");
        System.out.print("Seleziona un'opzione: ");

        String input = READER.readLine();
        if (input == null) {
            return 3;
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static LoginRequest authenticate() throws IOException {
        System.out.println("\n--- Autenticazione ---");
        String username = readRequiredString("Username: ");
        String password = readRequiredString("Password: ");
        return new LoginRequest(username, password);
    }

    public static UserRegistrationRequest register() throws IOException {
        System.out.println("\n--- Registrazione Nuovo Utente ---");
        String username = readRequiredString("Username (univoco): ");
        String password = readRequiredString("Password: ");
        String nome = readRequiredString("Nome: ");
        String cognome = readRequiredString("Cognome: ");
        LocalDate dataNascita = readDate("Data di nascita (AAAA-MM-GG): ");

        System.out.println("\n-- Indirizzo di Residenza (obbligatorio) --");
        String viaResidenza = readRequiredString("Via: ");
        String numResidenza = readRequiredString("Numero civico: ");
        String cittaResidenza = readRequiredString("Citta': ");
        String capResidenza = readRequiredString("CAP: ");

        String viaFatturazione = null;
        String numFatturazione = null;
        String cittaFatturazione = null;
        String capFatturazione = null;

        System.out.print("\nVuoi inserire un indirizzo di fatturazione diverso? (s/n): ");
        String rispostaFatturazione = READER.readLine();
        if (rispostaFatturazione != null && rispostaFatturazione.trim().equalsIgnoreCase("s")) {
            System.out.println("-- Indirizzo di Fatturazione --");
            viaFatturazione = readRequiredString("Via: ");
            numFatturazione = readRequiredString("Numero civico: ");
            cittaFatturazione = readRequiredString("Citta': ");
            capFatturazione = readRequiredString("CAP: ");
        }

        System.out.println("\n-- Recapito Preferito (obbligatorio) --");
        TipoRecapito tipoRecapito = readTipoRecapito();
        String valoreRecapito = readRequiredString(
                tipoRecapito == TipoRecapito.EMAIL
                        ? "Indirizzo email: "
                        : "Numero di telefono (es. +393331234567 o 3331234567): "
        );

        List<RecapitoItem> recapitiAggiuntivi = new ArrayList<>();
        while (true) {
            System.out.print("\nVuoi aggiungere un altro recapito? (s/n): ");
            String rispostaRecapito = READER.readLine();
            if (rispostaRecapito == null || rispostaRecapito.trim().equalsIgnoreCase("n")) {
                break;
            }
            if (rispostaRecapito.trim().equalsIgnoreCase("s")) {
                System.out.println("\n-- Recapito Aggiuntivo --");
                TipoRecapito tipoAggiuntivo = readTipoRecapito();
                String valoreAggiuntivo = readRequiredString(
                        tipoAggiuntivo == TipoRecapito.EMAIL
                                ? "Indirizzo email: "
                                : "Numero di telefono (es. +393331234567 o 3331234567): "
                );
                recapitiAggiuntivi.add(new RecapitoItem(tipoAggiuntivo, valoreAggiuntivo));
            } else {
                System.out.println("Risposta non valida. Inserisci 's' oppure 'n'.");
            }
        }

        return new UserRegistrationRequest(
                username,
                password,
                nome,
                cognome,
                Date.valueOf(dataNascita),
                viaResidenza,
                numResidenza,
                cittaResidenza,
                capResidenza,
                viaFatturazione,
                numFatturazione,
                cittaFatturazione,
                capFatturazione,
                tipoRecapito,
                valoreRecapito,
                recapitiAggiuntivi
        );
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

    private static LocalDate readDate(String prompt) throws IOException {
        while (true) {
            String input = readRequiredString(prompt);
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Formato data non valido. Usa il formato AAAA-MM-GG (es. 2000-05-15).");
            }
        }
    }

    private static TipoRecapito readTipoRecapito() throws IOException {
        while (true) {
            System.out.println("Tipologia recapito:");
            System.out.println("1. Numero di telefono");
            System.out.println("2. Email");
            System.out.print("Scelta: ");
            String choice = READER.readLine();
            if (choice != null) {
                switch (choice.trim()) {
                    case "1" -> {
                        return TipoRecapito.NUMERO_DI_TELEFONO;
                    }
                    case "2" -> {
                        return TipoRecapito.EMAIL;
                    }
                }
            }
            System.out.println("Scelta non valida. Inserisci 1 o 2.");
        }
    }
}