package com.sakila.data;

import com.sakila.entity.City;
import com.sakila.entity.Country;

import java.sql.*;

public class CityData extends DataContext<City> {

    private final CountryData countryData = new CountryData();

    @Override
    protected City mapResultSetToEntity(ResultSet rs) throws SQLException {

        Country c;
        try {
            c = countryData.get(rs.getInt("country_id"));
        } catch (Exception e) {
            throw new SQLException("Error obteniendo Country en CityData", e);
        }

        return new City(
                rs.getInt("city_id"),
                rs.getString("city"),
                c
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, City city) throws SQLException {
        ps.setString(1, city.getCity());
        ps.setInt(2, city.getCountry().getId());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, City city) throws SQLException {
        ps.setString(1, city.getCity());
        ps.setInt(2, city.getCountry().getId());
        ps.setInt(3, city.getId());
    }

    @Override
    protected String getTableName() {
        return "city";
    }

    @Override
    protected String getInsertSQL() {
        return "INSERT INTO city (city, country_id) VALUES (?, ?)";
    }

    @Override
    protected String getUpdateSQL() {
        return "UPDATE city SET city=?, country_id=? WHERE city_id=?";
    }

    @Override
    protected String getPrimaryKey() {
        return "city_id";
    }

    @Override
    protected String filterableColumns() {
        return "city";
    }
}
