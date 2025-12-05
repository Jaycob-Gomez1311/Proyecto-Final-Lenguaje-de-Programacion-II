package com.sakila.controllers;

import com.sakila.data.InventoryData;
import com.sakila.data.RentalData;
import com.sakila.entity.*;

import java.sql.Timestamp;
import java.util.List;

public class RentalController {

    private final RentalData data = new RentalData();
    private final InventoryData inventoryData = new InventoryData();

    private List<Rental> rentals;

    public void loadAll() throws Exception {
        rentals = data.getAll();
    }

    public List<Rental> list() {
        return rentals;
    }

    public boolean rentFilm(Customer customer, Film film) throws Exception {

        Inventory inv = inventoryData.findAvailableByFilm(film.getId());

        if (inv == null) return false;

        Rental r = new Rental(
                0,
                new Timestamp(System.currentTimeMillis()),
                inv,
                customer
        );

        data.post(r);

        return true;
    }
}
