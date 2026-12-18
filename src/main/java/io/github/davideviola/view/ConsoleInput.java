package io.github.davideviola.view;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;

final class ConsoleInput {

    private static final BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));

    private ConsoleInput() {
    }

    static String readLineOrThrowEof() throws IOException {
        String line = READER.readLine();
        if (line == null) {
            throw new EOFException("Flusso di input terminato.");
        }
        return line;
    }

    static int readMenuChoice(int eofChoice) throws IOException {
        String input = READER.readLine();
        if (input == null) {
            return eofChoice;
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static String readRequiredString(String prompt) throws IOException {
        while (true) {
            System.out.print(prompt);
            String line = readLineOrThrowEof();
            if (!line.trim().isEmpty()) {
                return line.trim();
            }
            System.out.println("Il campo non puo' essere vuoto. Riprova.");
        }
    }

    static String readRequiredPassword(String prompt) throws IOException {
        while (true) {
            System.out.print(prompt);
            String line = readLineOrThrowEof();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("La password non puo' essere vuota. Riprova.");
        }
    }

    static int readPositiveInt(String prompt) throws IOException {
        while (true) {
            String input = readRequiredString(prompt);
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.println("Inserisci un numero intero positivo.");
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero intero valido.");
            }
        }
    }

    static boolean readYesNo(String prompt) throws IOException {
        while (true) {
            System.out.print(prompt);
            String response = readLineOrThrowEof().trim();
            if (response.equalsIgnoreCase("s")) {
                return true;
            }
            if (response.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Risposta non valida. Inserisci 's' oppure 'n'.");
        }
    }
}
