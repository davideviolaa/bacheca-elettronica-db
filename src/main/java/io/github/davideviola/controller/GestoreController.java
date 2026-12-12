package io.github.davideviola.controller;

import io.github.davideviola.exception.ApplicationException;
import io.github.davideviola.exception.ControllerException;
import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dao.ConnectionFactory;
import io.github.davideviola.model.dao.CreateCategoryProcedureDAO;
import io.github.davideviola.model.dao.UserSalesReportProcedureDAO;
import io.github.davideviola.model.domain.Credenziali;
import io.github.davideviola.model.domain.Ruolo;
import io.github.davideviola.model.dto.CategoryCreationRequest;
import io.github.davideviola.model.dto.UserSalesReportRow;
import io.github.davideviola.view.GestoreView;

import java.io.EOFException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class GestoreController implements Controller {

    private final Credenziali credenziali;

    public GestoreController(Credenziali credenziali) {
        this.credenziali = credenziali;
    }

    @Override
    public void start() throws ApplicationException {
        try {
            ConnectionFactory.changeRole(Ruolo.GESTORE);
        } catch (SQLException e) {
            throw new ApplicationException("Errore nel cambio di ruolo verso gestore: " + e.getMessage(), e);
        }

        while (true) {
            int choice;
            try {
                choice = GestoreView.showMenu(credenziali.getUsername());
            } catch (EOFException e) {
                return;
            } catch (IOException e) {
                throw new ApplicationException("Errore nella lettura dell'input: " + e.getMessage(), e);
            }

            try {
                switch (choice) {
                    case 1 -> generaReportVendite();
                    case 2 -> inserisciCategoria();
                    case 3 -> {
                        return;
                    }
                    default -> throw new ControllerException("Scelta non valida.");
                }
            } catch (EOFException e) {
                return;
            } catch (ControllerException e) {
                GestoreView.showError(e.getMessage());
            } catch (IOException e) {
                throw new ApplicationException("Errore nella lettura dell'input: " + e.getMessage(), e);
            }
        }
    }

    private void generaReportVendite() throws ControllerException {
        try {
            List<UserSalesReportRow> report = new UserSalesReportProcedureDAO().execute();
            GestoreView.mostraReportVendite(report);
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    private void inserisciCategoria() throws IOException, ControllerException {
        CategoryCreationRequest request = GestoreView.chiediNuovaCategoria();
        try {
            new CreateCategoryProcedureDAO().execute(request);
            GestoreView.showMessage("Categoria '" + request.nomeCategoria() + "' inserita con successo.");
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }
}
