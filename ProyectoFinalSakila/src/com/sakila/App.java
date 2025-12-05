package com.sakila;

import com.sakila.controllers.*;
import com.sakila.entity.*;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CountryController countryC = new CountryController();
        CityController cityC = new CityController();
        AddressController addressC = new AddressController();
        CustomerController customerC = new CustomerController();
        FilmController filmC = new FilmController();
        RentalController rentalC = new RentalController();

        try {
            countryC.loadAll();
            cityC.loadAll();
            addressC.loadAll();
            customerC.loadAll();
            filmC.loadAll();
            rentalC.loadAll();
        } catch (Exception e) {
            e.printStackTrace();
        }

        int option = -1;

        while (option != 0) {
            System.out.println("\n========= SAKILA MENU =========");
            System.out.println("1. List Countries");
            System.out.println("2. Create Country");

            System.out.println("3. List Cities");
            System.out.println("4. Create City");

            System.out.println("5. List Addresses");
            System.out.println("6. Create Address");

            System.out.println("7. List Customers");
            System.out.println("8. Create Customer");

            System.out.println("9. List Films");
            System.out.println("10. Rent a Film");
            System.out.println("11. List Rentals");

            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    countryC.list().forEach(System.out::println);
                    break;

                case 2:
                    System.out.print("Enter country name: ");
                    String cname = sc.nextLine();
                    try {
                        countryC.create(cname);
                        System.out.println("Country created!");
                    } catch (Exception e) { e.printStackTrace(); }
                    break;

                case 3:
                    cityC.list().forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("City name: ");
                    String cityName = sc.nextLine();

                    System.out.print("Country ID: ");
                    int countryId = sc.nextInt();
                    sc.nextLine();

                    try {
                        Country selectedCountry = countryC.get(countryId);
                        if (selectedCountry == null)
                            System.out.println("Country not found!");
                        else {
                            cityC.create(cityName, selectedCountry);
                            System.out.println("City created!");
                        }
                    } catch (Exception e) { e.printStackTrace(); }
                    break;

                case 5:
                    addressC.list().forEach(System.out::println);
                    break;

                case 6:
                    System.out.print("Address text: ");
                    String addr = sc.nextLine();

                    System.out.print("District: ");
                    String district = sc.nextLine();

                    System.out.print("City ID: ");
                    int cityId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    try {
                        City selCity = cityC.get(cityId);
                        if (selCity == null)
                            System.out.println("City not found!");
                        else {
                            addressC.create(addr, district, selCity, phone);
                            System.out.println("Address created!");
                        }
                    } catch (Exception e) { e.printStackTrace(); }
                    break;

                case 7:
                    customerC.list().forEach(System.out::println);
                    break;

                case 8:
                    System.out.print("Store ID (1 ó 2): ");
                    int storeId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("First Name: ");
                    String fname = sc.nextLine();

                    System.out.print("Last Name: ");
                    String lname = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Address ID: ");
                    int addrId = sc.nextInt();
                    sc.nextLine();

                    try {
                        Address selectedAddress = addressC.get(addrId);
                        if (selectedAddress == null)
                            System.out.println("Address not found!");
                        else {
                            customerC.create(storeId, fname, lname, email, addrId);
                            System.out.println("Customer created!");
                        }
                    } catch (Exception e) { e.printStackTrace(); }
                    break;

                case 9:
                    filmC.list().forEach(System.out::println);
                    break;

                case 10:
                    System.out.print("Customer ID: ");
                    int custId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Film ID: ");
                    int filmId = sc.nextInt();
                    sc.nextLine();

                    try {
                        Customer cust = customerC.get(custId);
                        Film film = filmC.get(filmId);

                        if (cust == null)
                            System.out.println("Customer not found!");
                        else if (film == null)
                            System.out.println("Film not found!");
                        else {
                            boolean ok = rentalC.rentFilm(cust, film);
                            System.out.println(ok ? "Film rented!" : "Film not available.");
                        }

                    } catch (Exception e) { e.printStackTrace(); }
                    break;

                case 11:
                    rentalC.list().forEach(System.out::println);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        sc.close();
    }
}
