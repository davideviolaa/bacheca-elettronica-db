package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.MarkAsSoldRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MarkAdAsSoldProcedureDAO implements GenericProcedureDAO<MarkAsSoldRequest, List<String>> {

    @Override
    public List<String> execute(MarkAsSoldRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di aggiornamento vendita mancante.");
        }

        List<String> utentiDaNotificare = new ArrayList<>();

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call contrassegna_venduto(?, ?)}")) {
                cs.setInt(1, request.codiceAnnuncio());
                cs.setString(2, request.utenteRichiedente());

                if (cs.execute()) {
                    try (ResultSet rs = cs.getResultSet()) {
                        while (rs.next()) {
                            utentiDaNotificare.add(rs.getString("UtenteDaNotificare"));
                        }
                    }
                }
                return utentiDaNotificare;
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante l'aggiornamento dello stato di vendita dell'annuncio: " + e.getMessage(), e);
        }
    }
}
