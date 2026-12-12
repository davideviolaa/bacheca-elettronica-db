package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.PrivateMessageRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class SendPrivateMessageProcedureDAO implements GenericProcedureDAO<PrivateMessageRequest, Integer> {

    @Override
    public Integer execute(PrivateMessageRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di invio messaggio privato mancante.");
        }

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call invia_messaggio_privato(?, ?, ?, ?, ?)}")) {
                cs.setString(1, request.mittente());
                cs.setString(2, request.destinatario());
                cs.setInt(3, request.codiceAnnuncio());
                cs.setString(4, request.testo());
                cs.registerOutParameter(5, Types.INTEGER);

                cs.execute();
                return cs.getInt(5);
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante l'invio del messaggio privato: " + e.getMessage(), e);
        }
    }
}
