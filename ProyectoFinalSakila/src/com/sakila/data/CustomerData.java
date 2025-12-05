package com.sakila.data;

import com.sakila.entity.Customer;
import com.sakila.entity.Address;

import java.sql.*;

public class CustomerData extends DataContext<Customer> {

    private final AddressData addressData = new AddressData();

    @Override
    protected Customer mapResultSetToEntity(ResultSet rs) throws SQLException {

        Address addr;
        try {
            addr = addressData.get(rs.getInt("address_id"));
        } catch (Exception e) {
            throw new SQLException("Error obteniendo Address en CustomerData", e);
        }

        return new Customer(
                rs.getInt("customer_id"),
                rs.getInt("store_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("email"),
                addr,
                rs.getBoolean("active"),
                rs.getTimestamp("create_date")
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Customer c) throws SQLException {
        ps.setInt(1, c.getStoreId());
        ps.setString(2, c.getFirstName());
        ps.setString(3, c.getLastName());
        ps.setString(4, c.getEmail());
        ps.setInt(5, c.getAddress().getId());
        ps.setBoolean(6, c.isActive());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Customer c) throws SQLException {
        ps.setInt(1, c.getStoreId());
        ps.setString(2, c.getFirstName());
        ps.setString(3, c.getLastName());
        ps.setString(4, c.getEmail());
        ps.setInt(5, c.getAddress().getId());
        ps.setBoolean(6, c.isActive());
        ps.setInt(7, c.getId());
    }

    @Override
    protected String getTableName() {
        return "customer";
    }

    @Override
    protected String getInsertSQL() {
        return "INSERT INTO customer (store_id, first_name, last_name, email, address_id, active) VALUES (?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSQL() {
        return "UPDATE customer SET store_id=?, first_name=?, last_name=?, email=?, address_id=?, active=? WHERE customer_id=?";
    }

    @Override
    protected String getPrimaryKey() {
        return "customer_id";
    }

    @Override
    protected String filterableColumns() {
        return "first_name, last_name, email";
    }
}
