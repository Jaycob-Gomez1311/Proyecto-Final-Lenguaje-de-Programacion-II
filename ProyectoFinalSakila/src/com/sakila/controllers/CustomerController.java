package com.sakila.controllers;

import com.sakila.data.CustomerData;
import com.sakila.entity.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerController {

    private final CustomerData data = new CustomerData();
    private final List<Customer> cache = new ArrayList<>();

    public void loadAll() throws Exception {
        cache.clear();
        cache.addAll(data.getAll());
    }

    public List<Customer> list() {
        return cache;
    }

    // 🔥 Necesario para rentar películas
    public Customer get(int id) throws Exception {
        return data.get(id);
    }

    public Customer create(int storeId, String firstName, String lastName,
                           String email, int addressId) throws Exception {

        Customer c = new Customer();
        c.setStoreId(storeId);
        c.setFirstName(firstName);
        c.setLastName(lastName);
        c.setEmail(email);
        c.setAddress(null);      // NO usamos Address completo aquí
        c.setActive(true);

        // DataContext asigna automáticamente el ID generado
        data.post(c);
        cache.add(c);

        return c;
    }
}
