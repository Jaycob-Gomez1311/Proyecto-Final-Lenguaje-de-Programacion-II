package com.sakila.controllers;

import com.sakila.data.CityData;
import com.sakila.entity.City;
import com.sakila.entity.Country;

import java.util.ArrayList;
import java.util.List;

public class CityController {

    private final CityData dao = new CityData();
    private List<City> cache = new ArrayList<>();

    public void loadAll() throws Exception {
        cache = dao.getAll();
    }

    public List<City> list() {
        return cache;
    }

    // NUEVO: obtener ciudad por ID
    public City get(int id) throws Exception {
        return dao.get(id);
    }

    // Crear nueva ciudad
    public City create(String name, Country country) throws Exception {
        City c = new City();
        c.setCity(name);
        c.setCountry(country);

        dao.post(c);
        cache.add(c);

        return c;
    }

    public City update(int id, String newName, Country newCountry) throws Exception {
        City c = dao.get(id);
        if (c == null) return null;

        c.setCity(newName);
        c.setCountry(newCountry);

        return dao.put(c);
    }

    public boolean delete(int id) throws Exception {
        boolean result = dao.delete(id);
        if (result) cache.removeIf(x -> x.getId() == id);
        return result;
    }
}
