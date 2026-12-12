package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.AdCreationRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class CreateAdProcedureDAO implements GenericProcedureDAO<AdCreationRequest, Integer> {

    @Override
    public Integer execute(AdCreationRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di inserimento annuncio mancante.");
        }

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call inserisci_annuncio(?, ?, ?, ?)}")) {
                cs.setString(1, request.autore());
                cs.setString(2, request.categoria());
                cs.setString(3, request.descrizione());
                cs.registerOutParameter(4, Types.INTEGER);

                cs.execute();
                return cs.getInt(4);
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante l'inserimento dell'annuncio: " + e.getMessage(), e);
        }
    }
}
