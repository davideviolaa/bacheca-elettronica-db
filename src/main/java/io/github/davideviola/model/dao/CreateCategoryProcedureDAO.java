package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.CategoryCreationRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class CreateCategoryProcedureDAO implements GenericProcedureDAO<Void> {

    @Override
    public Void execute(Object... params) throws DAOException, SQLException {
        CategoryCreationRequest request = (CategoryCreationRequest) params[0];
        Connection conn = ConnectionFactory.getConnection();

        try (CallableStatement cs = conn.prepareCall("{call inserisci_categoria(?, ?)}")) {
            cs.setString(1, request.nomeCategoria());
            String padre = (request.categoriaPadre() == null || request.categoriaPadre().isBlank())
                    ? null
                    : request.categoriaPadre();
            cs.setString(2, padre);

            cs.execute();
            return null;
        } catch (SQLException e) {
            throw new DAOException("Errore durante l'inserimento della categoria: " + e.getMessage(), e);
        }
    }
}