package io.github.davideviola.view;

import io.github.davideviola.model.domain.TipoRecapito;
import io.github.davideviola.model.dto.LoginRequest;
import io.github.davideviola.model.dto.RecapitoItem;
import io.github.davideviola.model.dto.UserRegistrationRequest;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class LoginView {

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

        return ConsoleInput.readMenuChoice(3);
    }

    public static LoginRequest authenticate() throws IOException {
        System.out.println("\n--- Autenticazione ---");
        String username = ConsoleInput.readRequiredString("Username: ");
        String password = ConsoleInput.readRequiredPassword("Password: ");
        return new LoginRequest(username, password);
    }

    public static UserRegistrationRequest register() throws IOException {
        System.out.println("\n--- Registrazione Nuovo Utente ---");
        String username = ConsoleInput.readRequiredString("Username (univoco): ");
        String password = ConsoleInput.readRequiredPassword("Password: ");
        String nome = ConsoleInput.readRequiredString("Nome: ");
        String cognome = ConsoleInput.readRequiredString("Cognome: ");
        LocalDate dataNascita = readDate("Data di nascita (AAAA-MM-GG): ");

        System.out.println("\n-- Indirizzo di Residenza (obbligatorio) --");
        String viaResidenza = ConsoleInput.readRequiredString("Via: ");
        String numResidenza = ConsoleInput.readRequiredString("Numero civico: ");
        String cittaResidenza = ConsoleInput.readRequiredString("Citta': ");
        String capResidenza = ConsoleInput.readRequiredString("CAP: ");

        String viaFatturazione = null;
        String numFatturazione = null;
        String cittaFatturazione = null;
        String capFatturazione = null;

        if (ConsoleInput.readYesNo("\nVuoi inserire un indirizzo di fatturazione diverso? (s/n): ")) {
            System.out.println("-- Indirizzo di Fatturazione --");
            viaFatturazione = ConsoleInput.readRequiredString("Via: ");
            numFatturazione = ConsoleInput.readRequiredString("Numero civico: ");
            cittaFatturazione = ConsoleInput.readRequiredString("Citta': ");
            capFatturazione = ConsoleInput.readRequiredString("CAP: ");
        }

        System.out.println("\n-- Recapito Preferito (obbligatorio) --");
        TipoRecapito tipoRecapito = readTipoRecapito();
        String valoreRecapito = ConsoleInput.readRequiredString(
                tipoRecapito == TipoRecapito.EMAIL
                        ? "Indirizzo email: "
                        : "Numero di telefono (es. +393331234567 o 3331234567): "
        );

        List<RecapitoItem> recapitiAggiuntivi = new ArrayList<>();
        while (ConsoleInput.readYesNo("\nVuoi aggiungere un altro recapito? (s/n): ")) {
            System.out.println("\n-- Recapito Aggiuntivo --");
            TipoRecapito tipoAggiuntivo = readTipoRecapito();
            String valoreAggiuntivo = ConsoleInput.readRequiredString(
                    tipoAggiuntivo == TipoRecapito.EMAIL
                            ? "Indirizzo email: "
                            : "Numero di telefono (es. +393331234567 o 3331234567): "
            );
            recapitiAggiuntivi.add(new RecapitoItem(tipoAggiuntivo, valoreAggiuntivo));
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

    private static LocalDate readDate(String prompt) throws IOException {
        while (true) {
            String input = ConsoleInput.readRequiredString(prompt);
            try {
                LocalDate date = LocalDate.parse(input);
                if (date.isAfter(LocalDate.now())) {
                    System.out.println("La data di nascita non puo' essere nel futuro. Riprova.");
                    continue;
                }
                return date;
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
            String choice = ConsoleInput.readLineOrThrowEof().trim();
            switch (choice) {
                case "1" -> {
                    return TipoRecapito.NUMERO_DI_TELEFONO;
                }
                case "2" -> {
                    return TipoRecapito.EMAIL;
                }
                default -> System.out.println("Scelta non valida. Inserisci 1 o 2.");
            }
        }
    }
}
