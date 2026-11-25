package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.RecapitoItem;
import io.github.davideviola.model.dto.UserRegistrationRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class RegisterUserProcedureDAO implements GenericProcedureDAO<Void> {

    @Override
    public Void execute(Object... params) throws DAOException, SQLException {
        UserRegistrationRequest request = (UserRegistrationRequest) params[0];
        Connection conn = ConnectionFactory.getConnection();

        try (CallableStatement cs = conn.prepareCall("{call registra_utente(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {
            cs.setString(1, request.username());
            cs.setString(2, request.password());
            cs.setString(3, request.nome());
            cs.setString(4, request.cognome());
            cs.setDate(5, request.dataNascita());
            cs.setString(6, request.viaResidenza());
            cs.setString(7, request.numResidenza());
            cs.setString(8, request.cittaResidenza());
            cs.setString(9, request.capResidenza());
            cs.setString(10, request.viaFatturazione());
            cs.setString(11, request.numFatturazione());
            cs.setString(12, request.cittaFatturazione());
            cs.setString(13, request.capFatturazione());
            cs.setString(14, request.tipoRecapitoPreferito().getDbValue());
            cs.setString(15, request.valoreRecapitoPreferito());
            cs.setString(16, serializeRecapitiAggiuntivi(request.recapitiAggiuntivi()));

            cs.execute();
            return null;
        } catch (SQLException e) {
            throw new DAOException("Errore durante la registrazione: " + e.getMessage(), e);
        }
    }

    private String serializeRecapitiAggiuntivi(List<RecapitoItem> recapiti) {
        if (recapiti == null || recapiti.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < recapiti.size(); i++) {
            RecapitoItem item = recapiti.get(i);
            if (i > 0) {
                sb.append(",");
            }
            sb.append("{\"tipo\":\"").append(escapeJson(item.tipo().getDbValue()))
                    .append("\",\"valore\":\"").append(escapeJson(item.valore())).append("\"}");
        }
        sb.append("]");
        return sb.toString();
    }

    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}