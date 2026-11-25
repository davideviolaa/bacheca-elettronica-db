package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.domain.Annuncio;
import io.github.davideviola.model.dto.AdSearchRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SearchAdsByCategoryProcedureDAO implements GenericProcedureDAO<List<Annuncio>> {

    @Override
    public List<Annuncio> execute(Object... params) throws DAOException, SQLException {
        AdSearchRequest request = (AdSearchRequest) params[0];
        List<Annuncio> annunci = new ArrayList<>();
        Connection conn = ConnectionFactory.getConnection();

        try (CallableStatement cs = conn.prepareCall("{call ricerca_annunci_categoria(?)}")) {
            cs.setString(1, request.categoria());

            if (cs.execute()) {
                try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) {
                        Annuncio annuncio = new Annuncio(
                                rs.getInt("CodiceAnnuncio"),
                                rs.getString("Descrizione"),
                                false,
                                rs.getString("Autore"),
                                rs.getString("Categoria")
                        );
                        annunci.add(annuncio);
                    }
                }
            }
            return annunci;
        } catch (SQLException e) {
            throw new DAOException("Errore durante la ricerca degli annunci per categoria: " + e.getMessage(), e);
        }
    }
}