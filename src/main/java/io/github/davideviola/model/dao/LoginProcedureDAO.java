package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.domain.Credenziali;
import io.github.davideviola.model.domain.Ruolo;
import io.github.davideviola.model.dto.LoginRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class LoginProcedureDAO implements GenericProcedureDAO<LoginRequest, Credenziali> {

    @Override
    public Credenziali execute(LoginRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di login mancante.");
        }

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call login(?, ?, ?)}")) {
                cs.setString(1, request.username());
                cs.setString(2, request.password());
                cs.registerOutParameter(3, Types.INTEGER);
                cs.execute();

                int roleCode = cs.getInt(3);
                Ruolo ruolo = Ruolo.fromCode(roleCode);
                return new Credenziali(request.username(), request.password(), ruolo);
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante il login: " + e.getMessage(), e);
        }
    }
}
