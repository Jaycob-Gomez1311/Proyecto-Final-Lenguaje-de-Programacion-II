package com.sakila.entity;

public class Inventory extends Entity {

    private Film film;
    private int storeId;

    public Inventory() {}

    public Inventory(int id, Film film, int storeId) {
        super(id);
        this.film = film;
        this.storeId = storeId;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {   // <<--- NECESARIO
        this.film = film;
    }

    public int getStoreId() {
        return storeId;
    }

    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }

    @Override
    public String toString() {
        String title = (film != null) ? film.getTitle() : "UNKNOWN";
        return "Inventory { id=" + id + ", film=" + title + ", store=" + storeId + " }";
    }
}
