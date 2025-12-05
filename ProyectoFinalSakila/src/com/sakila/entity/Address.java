package com.sakila.entity;

public class Address extends Entity {

    private String address;
    private String district;
    private City city;
    private String phone;

    public Address() {}

    public Address(int id, String address, String district, City city, String phone) {
        super(id);
        this.address = address;
        this.district = district;
        this.city = city;
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Address { id=" + id +
                ", address='" + address + '\'' +
                ", district='" + district + '\'' +
                ", city=" + (city != null ? city.getCity() : "null") +
                ", phone='" + phone + '\'' +
                " }";
    }
}
