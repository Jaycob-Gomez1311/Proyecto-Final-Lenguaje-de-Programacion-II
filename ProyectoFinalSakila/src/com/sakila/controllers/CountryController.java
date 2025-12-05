package com.sakila.controllers;

import com.sakila.data.CountryData;
import com.sakila.entity.Country;

import java.util.ArrayList;
import java.util.List;

public class CountryController {

    private final CountryData dao = new CountryData();
    private List<Country> cache = new ArrayList<>();

    public void loadAll() throws Exception {
        cache = dao.getAll();
    }

    public List<Country> list() {
        return cache;
    }

    // NUEVO: obtener por ID
    public Country get(int id) throws Exception {
        return dao.get(id);
    }

    // Crear país
    public Country create(String name) throws Exception {
        Country c = new Country();
        c.setCountry(name);

        dao.post(c);
        cache.add(c);

        return c;
    }

    public Country update(int id, String newName) throws Exception {
        Country c = dao.get(id);
        if (c == null) return null;

        c.setCountry(newName);
        return dao.put(c);
    }

    public boolean delete(int id) throws Exception {
        boolean result = dao.delete(id);
        if (result) cache.removeIf(x -> x.getId() == id);
        return result;
    }
}
