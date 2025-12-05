package com.sakila.data;

import com.sakila.entity.Address;
import com.sakila.entity.City;

import java.sql.*;

public class AddressData extends DataContext<Address> {

    private final CityData cityData = new CityData();

    @Override
    protected Address mapResultSetToEntity(ResultSet rs) throws SQLException {
        City c = null;

        try {
            c = cityData.get(rs.getInt("city_id"));
        } catch (Exception e) {
            throw new SQLException("Error loading City for Address", e);
        }

        return new Address(
                rs.getInt("address_id"),
                rs.getString("address"),
                rs.getString("district"),
                c,
                rs.getString("phone")
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Address a) throws SQLException {
        ps.setString(1, a.getAddress());
        ps.setString(2, a.getDistrict());
        ps.setInt(3, a.getCity().getId());
        ps.setString(4, a.getPhone());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Address a) throws SQLException {
        ps.setString(1, a.getAddress());
        ps.setString(2, a.getDistrict());
        ps.setInt(3, a.getCity().getId());
        ps.setString(4, a.getPhone());
        ps.setInt(5, a.getId());
    }

    @Override
    protected String getTableName() {
        return "address";
    }

    @Override
    protected String getInsertSQL() {
        return "INSERT INTO address (address, district, city_id, phone) VALUES (?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSQL() {
        return "UPDATE address SET address=?, district=?, city_id=?, phone=? WHERE address_id=?";
    }

    @Override
    protected String getPrimaryKey() {
        return "address_id";
    }

    @Override
    protected String filterableColumns() {
        return "address, district, phone";
    }
}
