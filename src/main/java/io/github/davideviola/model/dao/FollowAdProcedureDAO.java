package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.FollowAdRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class FollowAdProcedureDAO implements GenericProcedureDAO<FollowAdRequest, Void> {

    @Override
    public Void execute(FollowAdRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di iscrizione alle notifiche mancante.");
        }

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call segui_annuncio(?, ?)}")) {
                cs.setString(1, request.utente());
                cs.setInt(2, request.codiceAnnuncio());

                cs.execute();
                return null;
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante l'iscrizione alle notifiche dell'annuncio: " + e.getMessage(), e);
        }
    }
}
