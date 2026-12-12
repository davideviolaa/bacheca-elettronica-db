package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.RecapitoItem;
import io.github.davideviola.model.dto.UserRegistrationRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;

public class RegisterUserProcedureDAO implements GenericProcedureDAO<UserRegistrationRequest, Void> {

    @Override
    public Void execute(UserRegistrationRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di registrazione mancante.");
        }
        if (request.tipoRecapitoPreferito() == null) {
            throw new DAOException("Tipologia del recapito preferito mancante.");
        }

        try {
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
                setStringOrNull(cs, 10, request.viaFatturazione());
                setStringOrNull(cs, 11, request.numFatturazione());
                setStringOrNull(cs, 12, request.cittaFatturazione());
                setStringOrNull(cs, 13, request.capFatturazione());
                cs.setString(14, request.tipoRecapitoPreferito().getDbValue());
                cs.setString(15, request.valoreRecapitoPreferito());
                cs.setString(16, serializeRecapitiAggiuntivi(request.recapitiAggiuntivi()));

                cs.execute();
                return null;
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante la registrazione: " + e.getMessage(), e);
        }
    }

    private void setStringOrNull(CallableStatement cs, int parameterIndex, String value) throws SQLException {
        if (value == null) {
            cs.setNull(parameterIndex, Types.VARCHAR);
        } else {
            cs.setString(parameterIndex, value);
        }
    }

    private String serializeRecapitiAggiuntivi(List<RecapitoItem> recapiti) throws DAOException {
        if (recapiti == null || recapiti.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < recapiti.size(); i++) {
            RecapitoItem item = recapiti.get(i);
            if (item == null || item.tipo() == null) {
                throw new DAOException("Recapito aggiuntivo non valido.");
            }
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
        StringBuilder escaped = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '\\' -> escaped.append("\\\\");
                case '"' -> escaped.append("\\\"");
                case '\b' -> escaped.append("\\b");
                case '\f' -> escaped.append("\\f");
                case '\n' -> escaped.append("\\n");
                case '\r' -> escaped.append("\\r");
                case '\t' -> escaped.append("\\t");
                default -> {
                    if (c < 0x20) {
                        escaped.append(String.format("\\u%04x", (int) c));
                    } else {
                        escaped.append(c);
                    }
                }
            }
        }
        return escaped.toString();
    }
}
