package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.domain.TipoRecapito;
import io.github.davideviola.model.dto.NotificationTarget;
import io.github.davideviola.model.dto.PublicCommentRequest;
import io.github.davideviola.model.dto.PublicCommentResult;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class CreatePublicCommentProcedureDAO implements GenericProcedureDAO<PublicCommentRequest, PublicCommentResult> {

    @Override
    public PublicCommentResult execute(PublicCommentRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di inserimento commento pubblico mancante.");
        }

        List<NotificationTarget> utentiDaNotificare = new ArrayList<>();

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call inserisci_commento_pubblico(?, ?, ?, ?)}")) {
                cs.setString(1, request.autore());
                cs.setInt(2, request.codiceAnnuncio());
                cs.setString(3, request.testo());
                cs.registerOutParameter(4, Types.INTEGER);

                boolean hasResults = cs.execute();
                if (hasResults) {
                    try (ResultSet rs = cs.getResultSet()) {
                        while (rs.next()) {
                            utentiDaNotificare.add(new NotificationTarget(
                                    rs.getString("UtenteDaNotificare"),
                                    TipoRecapito.fromDbValue(rs.getString("TipoRecapitoPreferito")),
                                    rs.getString("ValoreRecapitoPreferito")
                            ));
                        }
                    }
                }

                while (cs.getMoreResults() || cs.getUpdateCount() != -1) {
                    // Consuma eventuali pacchetti residui prima di leggere il parametro OUT in MySQL
                }

                int idCommento = cs.getInt(4);
                return new PublicCommentResult(idCommento, utentiDaNotificare);
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw new DAOException("Errore durante l'inserimento del commento pubblico: " + e.getMessage(), e);
        }
    }
}
