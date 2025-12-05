package com.sakila.data;

import com.sakila.entity.Country;
import java.sql.*;

public class CountryData extends DataContext<Country> {

    @Override
    protected Country mapResultSetToEntity(ResultSet rs) throws SQLException {
        return new Country(
                rs.getInt("country_id"),
                rs.getString("country")
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Country c) throws SQLException {
        ps.setString(1, c.getCountry());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Country c) throws SQLException {
        ps.setString(1, c.getCountry());
        ps.setInt(2, c.getId());
    }

    @Override
    protected String getTableName() {
        return "country";
    }

    @Override
    protected String getInsertSQL() {
        return "INSERT INTO country (country) VALUES (?)";
    }

    @Override
    protected String getUpdateSQL() {
        return "UPDATE country SET country=? WHERE country_id=?";
    }

    @Override
    protected String getPrimaryKey() {
        return "country_id";
    }

    @Override
    protected String filterableColumns() {
        return "country";
    }
}
