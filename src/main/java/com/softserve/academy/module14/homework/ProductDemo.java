package com.softserve.academy.module14.homework;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ProductDemo {

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>(List.of(
                new Product("Phone", LocalDate.of(2002, 1, 1), 4399.99),
                new Product("Computer", LocalDate.of(2026, 1, 1), 1399.99),
                new Product("Monitor", LocalDate.of(2026, 1, 1), 1399.99),
                new Product("Monitor", LocalDate.of(2023, 1, 1), 1399.99),
                new Product("TV", LocalDate.of(2021, 1, 1), 1399.99),
                new Product("Phone", LocalDate.of(2022, 1, 1), 4399.99),
                new Product("Fridge", LocalDate.of(2002, 1, 1), 1399.99),
                new Product("Phone", LocalDate.of(2024, 1, 1), 2399.99),
                new Product("TV", LocalDate.of(2001, 1, 1), 1399.99),
                new Product("Phone", LocalDate.of(1999, 1, 1), 5399.99),
                new Product("Monitor", LocalDate.of(2025, 1, 1), 1399.99),
                new Product("Computer", LocalDate.of(2026, 1, 1), 5399.99),
                new Product("Computer", LocalDate.of(2002, 1, 1), 1399.99),
                new Product("Mouse", LocalDate.of(2011, 1, 1), 1399.99),
                new Product("Keyboard", LocalDate.of(2002, 1, 1), 1399.99),
                new Product("Mouse", LocalDate.of(2026, 1, 1), 1399.99),
                new Product("TV", LocalDate.of(2002, 1, 1), 6399.99),
                new Product("Computer", LocalDate.of(2002, 1, 1), 1399.99),
                new Product("Phone", LocalDate.of(2026, 1, 1), 5399.99),
                new Product("Mouse", LocalDate.of(2002, 1, 1), 1399.99)));

        System.out.println("Only phones with price > 3000 and date more then 1 year: ");
        products.stream().filter(x -> x.getManufactureCategory().equals("Phone"))
                .filter(x -> x.getPrice() > 3000)
                .filter(x -> ChronoUnit.YEARS.between(x.getDate(), LocalDate.now()) > 1).toList()
                .forEach(System.out::println);
    }



}
