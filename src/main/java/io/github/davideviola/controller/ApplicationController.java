package io.github.davideviola.controller;

import io.github.davideviola.model.domain.Credenziali;

public class ApplicationController implements Controller {

    @Override
    public void start() {
        LoginController loginController = new LoginController();
        loginController.start();

        Credenziali cred = loginController.getCredenziali();
        if (cred == null || cred.getRuolo() == null) {
            throw new RuntimeException("Credenziali non valide");
        }

        switch (cred.getRuolo()) {
            case UTENTE -> new UtenteController(cred).start();
            case GESTORE -> new GestoreController(cred).start();
            default -> throw new RuntimeException("Credenziali non valide");
        }
    }
}