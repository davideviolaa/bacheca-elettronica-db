package io.github.davideviola.controller;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dao.ConnectionFactory;
import io.github.davideviola.model.dao.LoginProcedureDAO;
import io.github.davideviola.model.dao.RegisterUserProcedureDAO;
import io.github.davideviola.model.domain.Credenziali;
import io.github.davideviola.model.domain.Ruolo;
import io.github.davideviola.model.dto.LoginRequest;
import io.github.davideviola.model.dto.UserRegistrationRequest;
import io.github.davideviola.view.LoginView;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController implements Controller {

    private Credenziali cred;

    @Override
    public void start() {
        while (true) {
            int choice;
            try {
                choice = LoginView.showMenu();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            switch (choice) {
                case 1 -> {
                    if (eseguiLogin()) {
                        return;
                    }
                }
                case 2 -> eseguiRegistrazione();
                case 3 -> System.exit(0);
                default -> LoginView.showError("Scelta non valida.");
            }
        }
    }

    private boolean eseguiLogin() {
        try {
            LoginRequest request = LoginView.authenticate();
            Credenziali result = new LoginProcedureDAO().execute(request);

            if (result.getRuolo() == Ruolo.UTENTE || result.getRuolo() == Ruolo.GESTORE) {
                ConnectionFactory.changeRole(result.getRuolo());
                this.cred = result;
                return true;
            }

            LoginView.showError("Username o password non validi.");
            return false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            LoginView.showError(e.getMessage());
            return false;
        }
    }

    private void eseguiRegistrazione() {
        try {
            UserRegistrationRequest request = LoginView.register();
            new RegisterUserProcedureDAO().execute(request);
            LoginView.showMessage("Registrazione completata con successo! Ora puoi effettuare il login.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            LoginView.showError(e.getMessage());
        }
    }

    public Credenziali getCredenziali() {
        return cred;
    }
}