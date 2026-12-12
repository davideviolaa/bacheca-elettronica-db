package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;

import java.sql.SQLException;

public interface GenericProcedureDAO<I, O> {

    O execute(I input) throws DAOException, SQLException;
}
