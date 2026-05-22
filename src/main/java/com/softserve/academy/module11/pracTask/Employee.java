package com.softserve.academy.module11.pracTask;

public class Employee {

    private int Id;
    private String name;
    private String position;
    private double salary;
    private String year;

    public Employee(int id, String name, String position, double salary, String year) {
        Id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.year = year;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "ID: " + Id + ", name: " + name + ", position: " + position + ", salary: " + salary + ", year: " + year;
    }
}
