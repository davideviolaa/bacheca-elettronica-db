package io.github.davideviola.controller;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dao.CreateAdProcedureDAO;
import io.github.davideviola.model.dao.CreatePublicCommentProcedureDAO;
import io.github.davideviola.model.dao.FollowAdProcedureDAO;
import io.github.davideviola.model.dao.MarkAdAsSoldProcedureDAO;
import io.github.davideviola.model.dao.ReadUserMessagesProcedureDAO;
import io.github.davideviola.model.dao.SearchAdsByCategoryProcedureDAO;
import io.github.davideviola.model.dao.SendPrivateMessageProcedureDAO;
import io.github.davideviola.model.domain.Annuncio;
import io.github.davideviola.model.domain.Credenziali;
import io.github.davideviola.model.dto.AdCreationRequest;
import io.github.davideviola.model.dto.AdSearchRequest;
import io.github.davideviola.model.dto.FollowAdRequest;
import io.github.davideviola.model.dto.MarkAsSoldRequest;
import io.github.davideviola.model.dto.PrivateMessageRequest;
import io.github.davideviola.model.dto.PrivateMessageRow;
import io.github.davideviola.model.dto.PublicCommentRequest;
import io.github.davideviola.model.dto.PublicCommentResult;
import io.github.davideviola.model.dto.UserMessagesRequest;
import io.github.davideviola.view.UtenteView;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class UtenteController implements Controller {

    private final Credenziali credenziali;

    public UtenteController(Credenziali credenziali) {
        this.credenziali = credenziali;
    }

    @Override
    public void start() {
        while (true) {
            int choice;
            try {
                choice = UtenteView.showMenu();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            switch (choice) {
                case 1 -> ricercaAnnunciPerCategoria();
                case 2 -> inserisciAnnuncio();
                case 3 -> inviaMessaggioPrivato();
                case 4 -> inserisciCommentoPubblico();
                case 5 -> contrassegnaAnnuncioVenduto();
                case 6 -> seguiAnnuncio();
                case 7 -> leggiMessaggiPrivati();
                case 8 -> System.exit(0);
                default -> UtenteView.showError("Scelta non valida.");
            }
        }
    }

    private void ricercaAnnunciPerCategoria() {
        try {
            AdSearchRequest request = UtenteView.chiediRicercaCategoria();
            List<Annuncio> annunci = new SearchAdsByCategoryProcedureDAO().execute(request);
            UtenteView.mostraAnnunci(annunci);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            UtenteView.showError(e.getMessage());
        }
    }

    private void inserisciAnnuncio() {
        try {
            AdCreationRequest request = UtenteView.chiediNuovoAnnuncio(credenziali.getUsername());
            Integer codiceAnnuncio = new CreateAdProcedureDAO().execute(request);
            UtenteView.showMessage("Annuncio inserito con successo! Codice annuncio: " + codiceAnnuncio);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            UtenteView.showError(e.getMessage());
        }
    }

    private void inviaMessaggioPrivato() {
        try {
            PrivateMessageRequest request = UtenteView.chiediMessaggioPrivato(credenziali.getUsername());
            Integer idMessaggio = new SendPrivateMessageProcedureDAO().execute(request);
            UtenteView.showMessage("Messaggio privato inviato con successo! ID messaggio: " + idMessaggio);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            UtenteView.showError(e.getMessage());
        }
    }

    private void inserisciCommentoPubblico() {
        try {
            PublicCommentRequest request = UtenteView.chiediCommentoPubblico(credenziali.getUsername());
            PublicCommentResult result = new CreatePublicCommentProcedureDAO().execute(request);
            UtenteView.mostraRisultatoCommento(result);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            UtenteView.showError(e.getMessage());
        }
    }

    private void contrassegnaAnnuncioVenduto() {
        try {
            MarkAsSoldRequest request = UtenteView.chiediContrassegnaVenduto(credenziali.getUsername());
            List<String> utentiDaNotificare = new MarkAdAsSoldProcedureDAO().execute(request);
            UtenteView.mostraRisultatoVendita(request.codiceAnnuncio(), utentiDaNotificare);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            UtenteView.showError(e.getMessage());
        }
    }

    private void seguiAnnuncio() {
        try {
            FollowAdRequest request = UtenteView.chiediSeguiAnnuncio(credenziali.getUsername());
            new FollowAdProcedureDAO().execute(request);
            UtenteView.showMessage("Ora segui l'annuncio #" + request.codiceAnnuncio() + ".");
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (DAOException | SQLException e) {
            UtenteView.showError(e.getMessage());
        }
    }

    private void leggiMessaggiPrivati() {
        try {
            UserMessagesRequest request = new UserMessagesRequest(credenziali.getUsername());
            List<PrivateMessageRow> messaggi = new ReadUserMessagesProcedureDAO().execute(request);
            UtenteView.mostraMessaggiPrivati(messaggi);
        } catch (DAOException | SQLException e) {
            UtenteView.showError(e.getMessage());
        }
    }
}