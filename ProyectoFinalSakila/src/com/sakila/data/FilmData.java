package com.sakila.data;

import com.sakila.entity.Film;

import java.sql.*;

public class FilmData extends DataContext<Film> {

    @Override
    protected Film mapResultSetToEntity(ResultSet rs) throws SQLException {
        return new Film(
                rs.getInt("film_id"),
                rs.getString("title"),
                rs.getString("description")
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Film entity) {}
    @Override
    protected void setUpdateParameters(PreparedStatement ps, Film entity) {}

    @Override
    protected String getTableName() {
        return "film";
    }

    @Override
    protected String getInsertSQL() {
        return null; // No lo usaremos
    }

    @Override
    protected String getUpdateSQL() {
        return null; // No lo usaremos
    }

    @Override
    protected String getPrimaryKey() {
        return "film_id";
    }

    @Override
    protected String filterableColumns() {
        return "title, description";
    }
}
