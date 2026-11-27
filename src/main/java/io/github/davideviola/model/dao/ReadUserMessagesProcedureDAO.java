package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.PrivateMessageRow;
import io.github.davideviola.model.dto.UserMessagesRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReadUserMessagesProcedureDAO implements GenericProcedureDAO<List<PrivateMessageRow>> {

    @Override
    public List<PrivateMessageRow> execute(Object... params) throws DAOException, SQLException {
        if (params == null || params.length == 0 || !(params[0] instanceof UserMessagesRequest request)) {
            throw new DAOException("Parametro UserMessagesRequest mancante o non valido.");
        }

        List<PrivateMessageRow> messages = new ArrayList<>();
        Connection conn = ConnectionFactory.getConnection();

        try (CallableStatement cs = conn.prepareCall("{call leggi_messaggi_utente(?)}")) {
            cs.setString(1, request.utente());

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    messages.add(new PrivateMessageRow(
                            rs.getInt("IDMessaggio"),
                            rs.getString("Direzione"),
                            rs.getString("Mittente"),
                            rs.getString("Destinatario"),
                            rs.getString("Testo"),
                            rs.getInt("CodiceAnnuncio"),
                            rs.getString("DescrizioneAnnuncio"),
                            rs.getBoolean("AnnuncioVenduto")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante la lettura dei messaggi privati: " + e.getMessage(), e);
        }

        return messages;
    }
}