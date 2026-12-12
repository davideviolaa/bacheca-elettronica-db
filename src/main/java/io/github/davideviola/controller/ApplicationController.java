package io.github.davideviola.controller;

import io.github.davideviola.exception.ApplicationException;
import io.github.davideviola.model.domain.Credenziali;

public class ApplicationController implements Controller {

    @Override
    public void start() throws ApplicationException {
        LoginController loginController = new LoginController();
        loginController.start();

        Credenziali cred = loginController.getCredenziali();
        if (cred == null) {
            return;
        }
        if (cred.getRuolo() == null) {
            throw new ApplicationException("Credenziali non valide.");
        }

        switch (cred.getRuolo()) {
            case UTENTE -> new UtenteController(cred).start();
            case GESTORE -> new GestoreController(cred).start();
            default -> throw new ApplicationException("Ruolo non riconosciuto.");
        }
    }
}
