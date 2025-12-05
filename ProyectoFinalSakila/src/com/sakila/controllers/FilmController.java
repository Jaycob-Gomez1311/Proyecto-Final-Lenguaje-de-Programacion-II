package com.sakila.controllers;

import com.sakila.data.FilmData;
import com.sakila.entity.Film;

import java.util.List;

public class FilmController {

    private final FilmData data = new FilmData();
    private List<Film> films;

    public void loadAll() throws Exception {
        films = data.getAll();
    }

    public List<Film> list() {
        return films;
    }

    public Film get(int id) throws Exception {
        return data.get(id);
    }
}
