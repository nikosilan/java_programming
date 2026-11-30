package dao;

import datasource.MariaDbConnection;
import entity.Currency;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class CurrencyDao {

  
    public double getExchangeRate(String abbreviation) throws SQLException {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT rate FROM Currency WHERE abbreviation = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, abbreviation);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        }
        throw new SQLException("Currency " + abbreviation + " was not found in the database.");
    }

    
    public List<Currency> getAllCurrencies() throws SQLException {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT abbreviation, name, rate FROM Currency ORDER BY abbreviation";
        List<Currency> currencies = new ArrayList<>();

        try (Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                currencies.add(new Currency(rs.getString(1), rs.getString(2), rs.getDouble(3)));
            }
        }
        return currencies;
    }
}
