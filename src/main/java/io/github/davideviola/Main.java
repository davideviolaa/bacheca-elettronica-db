package io.github.davideviola;

import io.github.davideviola.controller.ApplicationController;
import io.github.davideviola.exception.ApplicationException;
import io.github.davideviola.model.dao.ConnectionFactory;

public class Main {

    public static void main(String[] args) {
        try {
            ApplicationController applicationController = new ApplicationController();
            applicationController.start();
        } catch (ApplicationException e) {
            System.err.println("\n[ERRORE] " + e.getMessage());
            System.exit(1);
        } catch (ExceptionInInitializerError e) {
            Throwable cause = (e.getCause() != null) ? e.getCause() : e;
            System.err.println("\n[ERRORE] Impossibile inizializzare la connessione al database: " + cause.getMessage());
            System.exit(1);
        } finally {
            ConnectionFactory.closeConnection();
        }
    }
}
