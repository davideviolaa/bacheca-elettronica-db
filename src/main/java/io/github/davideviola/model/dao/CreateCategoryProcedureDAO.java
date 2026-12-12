package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.CategoryCreationRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class CreateCategoryProcedureDAO implements GenericProcedureDAO<CategoryCreationRequest, Void> {

    @Override
    public Void execute(CategoryCreationRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di inserimento categoria mancante.");
        }

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call inserisci_categoria(?, ?)}")) {
                cs.setString(1, request.nomeCategoria());
                String padre = (request.categoriaPadre() == null || request.categoriaPadre().isBlank())
                        ? null
                        : request.categoriaPadre();
                if (padre == null) {
                    cs.setNull(2, Types.VARCHAR);
                } else {
                    cs.setString(2, padre);
                }

                cs.execute();
                return null;
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante l'inserimento della categoria: " + e.getMessage(), e);
        }
    }
}
