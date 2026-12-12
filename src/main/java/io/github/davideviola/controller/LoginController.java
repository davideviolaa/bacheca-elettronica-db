package io.github.davideviola.controller;

import io.github.davideviola.exception.ApplicationException;
import io.github.davideviola.exception.ControllerException;
import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dao.LoginProcedureDAO;
import io.github.davideviola.model.dao.RegisterUserProcedureDAO;
import io.github.davideviola.model.domain.Credenziali;
import io.github.davideviola.model.domain.Ruolo;
import io.github.davideviola.model.dto.LoginRequest;
import io.github.davideviola.model.dto.UserRegistrationRequest;
import io.github.davideviola.view.LoginView;

import java.io.EOFException;
import java.io.IOException;

public class LoginController implements Controller {

    private Credenziali cred;

    @Override
    public void start() throws ApplicationException {
        while (true) {
            int choice;
            try {
                choice = LoginView.showMenu();
            } catch (EOFException e) {
                return;
            } catch (IOException e) {
                throw new ApplicationException("Errore nella lettura dell'input: " + e.getMessage(), e);
            }

            try {
                switch (choice) {
                    case 1 -> {
                        if (eseguiLogin()) {
                            return;
                        }
                    }
                    case 2 -> eseguiRegistrazione();
                    case 3 -> {
                        return;
                    }
                    default -> throw new ControllerException("Scelta non valida.");
                }
            } catch (EOFException e) {
                return;
            } catch (ControllerException e) {
                LoginView.showError(e.getMessage());
            } catch (IOException e) {
                throw new ApplicationException("Errore nella lettura dell'input: " + e.getMessage(), e);
            }
        }
    }

    private boolean eseguiLogin() throws IOException, ControllerException {
        LoginRequest request = LoginView.authenticate();
        try {
            Credenziali result = new LoginProcedureDAO().execute(request);

            if (result.getRuolo() == Ruolo.UTENTE || result.getRuolo() == Ruolo.GESTORE) {
                this.cred = result;
                return true;
            }

            throw new ControllerException("Username o password non validi.");
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    private void eseguiRegistrazione() throws IOException, ControllerException {
        UserRegistrationRequest request = LoginView.register();
        try {
            new RegisterUserProcedureDAO().execute(request);
            LoginView.showMessage("Registrazione completata con successo! Ora puoi effettuare il login.");
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    public Credenziali getCredenziali() {
        return cred;
    }
}
