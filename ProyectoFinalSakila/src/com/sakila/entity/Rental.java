package com.sakila.entity;

import java.sql.Timestamp;

public class Rental extends Entity {

    private Timestamp rentalDate;
    private Inventory inventory;
    private Customer customer;

    public Rental() {}

    public Rental(int id, Timestamp rentalDate, Inventory inventory, Customer customer) {
        super(id);
        this.rentalDate = rentalDate;
        this.inventory = inventory;
        this.customer = customer;
    }

    public Timestamp getRentalDate() { return rentalDate; }
    public void setRentalDate(Timestamp rentalDate) { this.rentalDate = rentalDate; }

    public Inventory getInventory() { return inventory; }
    public void setInventory(Inventory inventory) { this.inventory = inventory; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    @Override
    public String toString() {

        String filmTitle = "UNKNOWN FILM";
        int filmId = -1;

        if (inventory != null && inventory.getFilm() != null) {
            filmTitle = inventory.getFilm().getTitle();
            filmId = inventory.getFilm().getId();
        }

        String customerName =
                customer != null
                        ? customer.getFirstName() + " " + customer.getLastName()
                        : "UNKNOWN CUSTOMER";

        return "Rental { id=" + id +
                ", film=" + filmId + " - " + filmTitle +
                ", customer='" + customerName +
                "', date=" + rentalDate +
                " }";
    }
}
