package io.github.davideviola.model.dao;

import io.github.davideviola.exception.DAOException;
import io.github.davideviola.model.dto.UserSalesReportRow;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserSalesReportProcedureDAO implements GenericProcedureDAO<List<UserSalesReportRow>> {

    @Override
    public List<UserSalesReportRow> execute(Object... params) throws DAOException, SQLException {
        List<UserSalesReportRow> report = new ArrayList<>();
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
        } catch (SQLException e) {
            throw new DAOException("Errore durante la generazione del report vendite utenti: " + e.getMessage(), e);
        }
    }
}