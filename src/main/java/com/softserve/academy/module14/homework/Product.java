package com.softserve.academy.module14.homework;

import java.time.LocalDate;
import java.util.Optional;

public class Product {

    private String manufactureCategory;
    private LocalDate date;
    private double price;

    public Product(String manufactureCategory, LocalDate date, double price) {
        this.manufactureCategory = manufactureCategory;
        this.date = date;
        this.price = price;
    }


    public String getManufactureCategory() {
        return manufactureCategory;
    }

    public void setManufactureCategory(String manufactureCategory) {
        this.manufactureCategory = manufactureCategory;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Manufacture Category: " + manufactureCategory + ", Date: " + date + ", Price: " + price;
    }
}
