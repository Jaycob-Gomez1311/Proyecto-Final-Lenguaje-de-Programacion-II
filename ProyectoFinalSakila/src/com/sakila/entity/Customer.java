package com.sakila.entity;

import java.sql.Timestamp;

public class Customer extends Entity {

    private int storeId;
    private String firstName;
    private String lastName;
    private String email;
    private Address address;
    private boolean active;
    private Timestamp createDate;

    public Customer() {}

    public Customer(
            int id,
            int storeId,
            String firstName,
            String lastName,
            String email,
            Address address,
            boolean active,
            Timestamp createDate
    ) {
        super(id);
        this.storeId = storeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.address = address;
        this.active = active;
        this.createDate = createDate;
    }

    public int getStoreId() {
        return storeId;
    }

    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Timestamp getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Timestamp createDate) {
        this.createDate = createDate;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return id + " - " +
                firstName + " " + lastName +
                " | Email: " + email +
                " | AddressId: " + (address != null ? address.getId() : "No Address");
    }
}
