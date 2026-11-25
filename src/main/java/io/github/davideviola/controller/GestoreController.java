package io.github.davideviola.controller;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dao.CreateCategoryProcedureDAO;
import io.github.davideviola.model.dao.SearchAdsByCategoryProcedureDAO;
import io.github.davideviola.model.dao.UserSalesReportProcedureDAO;
import io.github.davideviola.model.domain.Annuncio;
import io.github.davideviola.model.domain.Credenziali;
import io.github.davideviola.model.dto.AdSearchRequest;
import io.github.davideviola.model.dto.CategoryCreationRequest;
import io.github.davideviola.model.dto.UserSalesReportRow;
import io.github.davideviola.view.GestoreView;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class GestoreController implements Controller {

    private final Credenziali credenziali;

    public GestoreController(Credenziali credenziali) {
        this.credenziali = credenziali;
    }

    @Override
    public void start() {
        while (true) {
            int choice;
            try {
                choice = GestoreView.showMenu();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            switch (choice) {
                case 1 -> generaReportVendite();
                case 2 -> inserisciCategoria();
                case 3 -> ricercaAnnunciPerCategoria();
                case 4 -> System.exit(0);
                default -> GestoreView.showError("Scelta non valida.");
            }
        }
    }

    private void generaReportVendite() {
        try {
            List<UserSalesReportRow> report = new UserSalesReportProcedureDAO().execute();
            GestoreView.mostraReportVendite(report);
        } catch (DAOException | SQLException e) {
            GestoreView.showError(e.getMessage());
        }
    }

    private void inserisciCategoria() {
        try {
            CategoryCreationRequest request = GestoreView.chiediNuovaCategoria();
            new CreateCategoryProcedureDAO().execute(request);
            GestoreView.showMessage("Categoria '" + request.nomeCategoria() + "' inserita con successo.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            GestoreView.showError(e.getMessage());
        }
    }

    private void ricercaAnnunciPerCategoria() {
        try {
            AdSearchRequest request = GestoreView.chiediRicercaCategoria();
            List<Annuncio> annunci = new SearchAdsByCategoryProcedureDAO().execute(request);
            GestoreView.mostraAnnunci(annunci);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            GestoreView.showError(e.getMessage());
        }
    }
}