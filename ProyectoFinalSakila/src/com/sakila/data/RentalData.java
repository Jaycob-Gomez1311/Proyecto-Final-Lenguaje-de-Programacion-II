package com.sakila.data;

import com.sakila.entity.*;

import java.sql.*;

public class RentalData extends DataContext<Rental> {

    private final InventoryData inventoryData = new InventoryData();
    private final CustomerData customerData = new CustomerData();

    @Override
    protected Rental mapResultSetToEntity(ResultSet rs) throws SQLException {
        try {
            Inventory inv = inventoryData.get(rs.getInt("inventory_id"));
            Customer cust = customerData.get(rs.getInt("customer_id"));

            // Asegurar siempre film no-nulo
            if (inv != null && inv.getFilm() == null) {
                Film fake = new Film();
                fake.setId(0);
                fake.setTitle("UNKNOWN");
                inv.setFilm(fake);
            }

            return new Rental(
                    rs.getInt("rental_id"),
                    rs.getTimestamp("rental_date"),
                    inv,
                    cust
            );

        } catch (Exception e) {
            throw new RuntimeException("Error loading rental", e);
        }
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Rental r) throws SQLException {
        ps.setTimestamp(1, r.getRentalDate());
        ps.setInt(2, r.getInventory().getId());
        ps.setInt(3, r.getCustomer().getId());
        ps.setInt(4, 1); // staff_id por defecto
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Rental entity) {}

    @Override
    protected String getTableName() {
        return "rental";
    }

    @Override
    protected String getInsertSQL() {
        return "INSERT INTO rental (rental_date, inventory_id, customer_id, staff_id) VALUES (?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSQL() { return null; }

    @Override
    protected String getPrimaryKey() { return "rental_id"; }

    @Override
    protected String filterableColumns() { return ""; }
}
