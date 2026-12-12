package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.domain.Annuncio;
import io.github.davideviola.model.domain.CommentoPubblico;
import io.github.davideviola.model.dto.AdSearchRequest;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SearchAdsByCategoryProcedureDAO implements GenericProcedureDAO<AdSearchRequest, List<Annuncio>> {

    @Override
    public List<Annuncio> execute(AdSearchRequest request) throws DAOException {
        if (request == null) {
            throw new DAOException("Richiesta di ricerca annunci mancante.");
        }

        List<Annuncio> annunci = new ArrayList<>();

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call ricerca_annunci_categoria(?)}")) {
                cs.setString(1, request.categoria());

                if (cs.execute()) {
                    Map<Integer, Annuncio> annunciById = new LinkedHashMap<>();

                    try (ResultSet rsAnnunci = cs.getResultSet()) {
                        while (rsAnnunci.next()) {
                            Annuncio annuncio = new Annuncio(
                                    rsAnnunci.getInt("CodiceAnnuncio"),
                                    rsAnnunci.getString("Descrizione"),
                                    false,
                                    rsAnnunci.getString("Autore"),
                                    rsAnnunci.getString("Categoria")
                            );
                            annunci.add(annuncio);
                            annunciById.put(annuncio.getCodiceAnnuncio(), annuncio);
                        }
                    }

                    if (cs.getMoreResults()) {
                        try (ResultSet rsCommenti = cs.getResultSet()) {
                            while (rsCommenti.next()) {
                                int codiceAnnuncio = rsCommenti.getInt("Annuncio");
                                Annuncio annuncio = annunciById.get(codiceAnnuncio);
                                if (annuncio != null) {
                                    CommentoPubblico commento = new CommentoPubblico(
                                            rsCommenti.getInt("IDCommento"),
                                            rsCommenti.getString("Testo"),
                                            rsCommenti.getString("Autore"),
                                            codiceAnnuncio
                                    );
                                    annuncio.addCommento(commento);
                                }
                            }
                        }
                    }
                }
                return annunci;
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante la ricerca degli annunci per categoria: " + e.getMessage(), e);
        }
    }
}
