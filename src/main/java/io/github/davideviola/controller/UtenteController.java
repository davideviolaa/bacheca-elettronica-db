package io.github.davideviola.controller;

import io.github.davideviola.exception.ApplicationException;
import io.github.davideviola.exception.ControllerException;
import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dao.ConnectionFactory;
import io.github.davideviola.model.dao.CreateAdProcedureDAO;
import io.github.davideviola.model.dao.CreatePublicCommentProcedureDAO;
import io.github.davideviola.model.dao.FollowAdProcedureDAO;
import io.github.davideviola.model.dao.MarkAdAsSoldProcedureDAO;
import io.github.davideviola.model.dao.ReadUserMessagesProcedureDAO;
import io.github.davideviola.model.dao.SearchAdsByCategoryProcedureDAO;
import io.github.davideviola.model.dao.SendPrivateMessageProcedureDAO;
import io.github.davideviola.model.domain.Annuncio;
import io.github.davideviola.model.domain.Credenziali;
import io.github.davideviola.model.domain.Ruolo;
import io.github.davideviola.model.dto.AdCreationRequest;
import io.github.davideviola.model.dto.AdSearchRequest;
import io.github.davideviola.model.dto.FollowAdRequest;
import io.github.davideviola.model.dto.MarkAsSoldRequest;
import io.github.davideviola.model.dto.NotificationTarget;
import io.github.davideviola.model.dto.PrivateMessageRequest;
import io.github.davideviola.model.dto.PrivateMessageRow;
import io.github.davideviola.model.dto.PublicCommentRequest;
import io.github.davideviola.model.dto.PublicCommentResult;
import io.github.davideviola.model.dto.UserMessagesRequest;
import io.github.davideviola.view.UtenteView;

import java.io.EOFException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class UtenteController implements Controller {

    private final Credenziali credenziali;

    public UtenteController(Credenziali credenziali) {
        this.credenziali = credenziali;
    }

    @Override
    public void start() throws ApplicationException {
        try {
            ConnectionFactory.changeRole(Ruolo.UTENTE);
        } catch (SQLException e) {
            throw new ApplicationException("Errore nel cambio di ruolo verso utente: " + e.getMessage(), e);
        }

        while (true) {
            int choice;
            try {
                choice = UtenteView.showMenu(credenziali.getUsername());
            } catch (EOFException e) {
                return;
            } catch (IOException e) {
                throw new ApplicationException("Errore nella lettura dell'input: " + e.getMessage(), e);
            }

            try {
                switch (choice) {
                    case 1 -> ricercaAnnunciPerCategoria();
                    case 2 -> inserisciAnnuncio();
                    case 3 -> inviaMessaggioPrivato();
                    case 4 -> inserisciCommentoPubblico();
                    case 5 -> contrassegnaAnnuncioVenduto();
                    case 6 -> seguiAnnuncio();
                    case 7 -> leggiMessaggiPrivati();
                    case 8 -> {
                        return;
                    }
                    default -> throw new ControllerException("Scelta non valida.");
                }
            } catch (EOFException e) {
                return;
            } catch (ControllerException e) {
                UtenteView.showError(e.getMessage());
            } catch (IOException e) {
                throw new ApplicationException("Errore nella lettura dell'input: " + e.getMessage(), e);
            }
        }
    }

    private void ricercaAnnunciPerCategoria() throws IOException, ControllerException {
        AdSearchRequest request = UtenteView.chiediRicercaCategoria();
        try {
            List<Annuncio> annunci = new SearchAdsByCategoryProcedureDAO().execute(request);
            UtenteView.mostraAnnunci(annunci);
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    private void inserisciAnnuncio() throws IOException, ControllerException {
        AdCreationRequest request = UtenteView.chiediNuovoAnnuncio(credenziali.getUsername());
        try {
            Integer codiceAnnuncio = new CreateAdProcedureDAO().execute(request);
            UtenteView.showMessage("Annuncio inserito con successo! Codice annuncio: " + codiceAnnuncio);
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    private void inviaMessaggioPrivato() throws IOException, ControllerException {
        PrivateMessageRequest request = UtenteView.chiediMessaggioPrivato(credenziali.getUsername());
        try {
            Integer idMessaggio = new SendPrivateMessageProcedureDAO().execute(request);
            UtenteView.showMessage("Messaggio privato inviato con successo! ID messaggio: " + idMessaggio);
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    private void inserisciCommentoPubblico() throws IOException, ControllerException {
        PublicCommentRequest request = UtenteView.chiediCommentoPubblico(credenziali.getUsername());
        try {
            PublicCommentResult result = new CreatePublicCommentProcedureDAO().execute(request);
            UtenteView.mostraRisultatoCommento(result);
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    private void contrassegnaAnnuncioVenduto() throws IOException, ControllerException {
        MarkAsSoldRequest request = UtenteView.chiediContrassegnaVenduto(credenziali.getUsername());
        try {
            List<NotificationTarget> utentiDaNotificare = new MarkAdAsSoldProcedureDAO().execute(request);
            UtenteView.mostraRisultatoVendita(request.codiceAnnuncio(), utentiDaNotificare);
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    private void seguiAnnuncio() throws IOException, ControllerException {
        FollowAdRequest request = UtenteView.chiediSeguiAnnuncio(credenziali.getUsername());
        try {
            new FollowAdProcedureDAO().execute(request);
            UtenteView.showMessage("Ora segui l'annuncio #" + request.codiceAnnuncio() + ".");
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }

    private void leggiMessaggiPrivati() throws ControllerException {
        try {
            UserMessagesRequest request = new UserMessagesRequest(credenziali.getUsername());
            List<PrivateMessageRow> messaggi = new ReadUserMessagesProcedureDAO().execute(request);
            UtenteView.mostraMessaggiPrivati(messaggi);
        } catch (DAOException e) {
            throw new ControllerException(e.getMessage(), e);
        }
    }
}
