package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.UserSalesReportRow;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserSalesReportProcedureDAO implements GenericProcedureDAO<Void, List<UserSalesReportRow>> {

    @Override
    public List<UserSalesReportRow> execute(Void input) throws DAOException {
        List<UserSalesReportRow> report = new ArrayList<>();

        try {
            Connection conn = ConnectionFactory.getConnection();
            try (CallableStatement cs = conn.prepareCall("{call report_vendite_utenti()}")) {
                if (cs.execute()) {
                    try (ResultSet rs = cs.getResultSet()) {
                        while (rs.next()) {
                            UserSalesReportRow row = new UserSalesReportRow(
                                    rs.getString("Username"),
                                    rs.getString("Nome"),
                                    rs.getString("Cognome"),
                                    rs.getInt("AnnunciTotali"),
                                    rs.getInt("AnnunciVenduti"),
                                    rs.getBigDecimal("PercentualeVenduti")
                            );
                            report.add(row);
                        }
                    }
                }
                return report;
            }
        } catch (SQLException e) {
            throw new DAOException("Errore durante la generazione del report vendite utenti: " + e.getMessage(), e);
        }
    }

    public List<UserSalesReportRow> execute() throws DAOException {
        return execute(null);
    }
}
