package com.sakila.data;

import com.sakila.db.JDBCManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public abstract class DataContext<T> implements iDatapost<T> {

    protected final Connection getConnection() throws SQLException {
        return JDBCManager.getConnection();
    }

    // MÉTODOS QUE SE IMPLEMENTAN EN LOS HIJOS
    protected abstract T mapResultSetToEntity(ResultSet rs) throws SQLException;
    protected abstract void setInsertParameters(PreparedStatement ps, T entity) throws SQLException;
    protected abstract void setUpdateParameters(PreparedStatement ps, T entity) throws SQLException;
    protected abstract String getTableName();
    protected abstract String getInsertSQL();
    protected abstract String getUpdateSQL();
    protected abstract String getPrimaryKey();
    protected String filterableColumns() { return ""; }

    // ==========================================================
    // CRUD UNIVERSAL
    // ==========================================================

    @Override
    public final T post(T entity) throws Exception {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(getInsertSQL(), Statement.RETURN_GENERATED_KEYS)) {

            setInsertParameters(ps, entity);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int newId = keys.getInt(1);

                    try {
                        entity.getClass().getMethod("setId", int.class).invoke(entity, newId);
                    } catch (Exception ignored) {}
                }
            }
        }
        return entity;
    }

    @Override
    public final T get(int id) throws Exception {

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE " + getPrimaryKey() + " = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEntity(rs);
                }
            }
        }
        return null;
    }

    @Override
    public final List<T> getAll() throws Exception {
        String sql;

        if (tableHasActiveColumn()) {
            sql = "SELECT * FROM " + getTableName() + " WHERE active = 1";
        } else {
            sql = "SELECT * FROM " + getTableName();
        }

        List<T> list = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToEntity(rs));
            }
        }
        return list;
    }

    private boolean tableHasActiveColumn() {
        try (Connection conn = getConnection();
             ResultSet rs = conn.getMetaData().getColumns(null, null, getTableName(), "active")) {
            return rs.next();
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public final List<T> get(String filter) throws Exception {   // ← AQUÍ ESTABA EL ERROR

        String cols = filterableColumns();

        if (cols.trim().isEmpty()) return new ArrayList<>();

        String sql;

        if (tableHasActiveColumn()) {
            sql = "SELECT * FROM " + getTableName() +
                    " WHERE active = 1 AND CONCAT_WS(' ', " + cols + ") LIKE ?";
        } else {
            sql = "SELECT * FROM " + getTableName() +
                    " WHERE CONCAT_WS(' ', " + cols + ") LIKE ?";
        }

        List<T> list = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + filter + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToEntity(rs));
                }
            }
        }
        return list;
    }

    @Override
    public final T put(T entity) throws Exception {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(getUpdateSQL())) {

            setUpdateParameters(ps, entity);
            ps.executeUpdate();
        }
        return entity;
    }

    @Override
    public final boolean delete(int id) throws Exception {
        if (!tableHasActiveColumn())
            throw new Exception("Tabla " + getTableName() + " no tiene columna 'active'.");

        String sql = "UPDATE " + getTableName() +
                " SET active = 0 WHERE " + getPrimaryKey() + " = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
