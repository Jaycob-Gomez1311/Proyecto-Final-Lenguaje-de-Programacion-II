package com.sakila.controllers;

import com.sakila.data.AddressData;
import com.sakila.entity.Address;
import com.sakila.entity.City;

import java.util.ArrayList;
import java.util.List;

public class AddressController {

    private final AddressData dao = new AddressData();
    private List<Address> cache = new ArrayList<>();

    public void loadAll() throws Exception {
        cache = dao.getAll();
    }

    public List<Address> list() {
        return cache;
    }

    public Address get(int id) throws Exception {
        return dao.get(id);
    }

    public Address create(String address, String district, City city, String phone) throws Exception {
        Address a = new Address();
        a.setAddress(address);
        a.setDistrict(district);
        a.setCity(city);
        a.setPhone(phone);

        dao.post(a);
        cache.add(a);

        return a;
    }
}
