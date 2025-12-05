package com.sakila.data;

import com.sakila.entity.Film;
import com.sakila.entity.Inventory;

import java.sql.*;

public class InventoryData extends DataContext<Inventory> {

    @Override
    protected Inventory mapResultSetToEntity(ResultSet rs) throws SQLException {

        // Film mínimo (lazy)
        Film film = new Film();
        film.setId(rs.getInt("film_id"));

        return new Inventory(
                rs.getInt("inventory_id"),
                film,
                rs.getInt("store_id")
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Inventory inv) throws SQLException {
        ps.setInt(1, inv.getFilm().getId());
        ps.setInt(2, inv.getStoreId());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Inventory inv) throws SQLException {
        ps.setInt(1, inv.getFilm().getId());
        ps.setInt(2, inv.getStoreId());
        ps.setInt(3, inv.getId());
    }

    @Override
    protected String getTableName() {
        return "inventory";
    }

    @Override
    protected String getInsertSQL() {
        return "INSERT INTO inventory (film_id, store_id) VALUES (?, ?)";
    }

    @Override
    protected String getUpdateSQL() {
        return "UPDATE inventory SET film_id=?, store_id=? WHERE inventory_id=?";
    }

    @Override
    protected String getPrimaryKey() {
        return "inventory_id";
    }

    @Override
    protected String filterableColumns() {
        return "";
    }

    // ============================================
    //   FIND AVAILABLE COPY OF A FILM
    // ============================================
    public Inventory findAvailableByFilm(int filmId) throws Exception {

        String sql = """
                SELECT * FROM inventory 
                WHERE film_id = ?
                  AND inventory_id NOT IN (
                      SELECT inventory_id 
                      FROM rental
                      WHERE return_date IS NULL
                  )
                LIMIT 1
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, filmId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEntity(rs);
                }
            }
        }

        return null;
    }
}
