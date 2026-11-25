package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;

import java.sql.SQLException;

public interface GenericProcedureDAO<P> {

    P execute(Object... params) throws DAOException, SQLException;
}