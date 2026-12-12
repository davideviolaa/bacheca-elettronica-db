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

public class ReadUserMessagesProcedureDAO implements GenericProcedureDAO<UserMessagesRequest, List<PrivateMessageRow>> {

    @Override
    public List<PrivateMessageRow> execute(UserMessagesRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di lettura messaggi mancante.");
        }

        List<PrivateMessageRow> messages = new ArrayList<>();

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call leggi_messaggi_utente(?)}")) {
                cs.setString(1, request.utente());

                if (cs.execute()) {
                    try (ResultSet rs = cs.getResultSet()) {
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
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante la lettura dei messaggi privati: " + e.getMessage(), e);
        }

        return messages;
    }
}
