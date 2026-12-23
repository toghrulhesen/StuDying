package oop.inheritanceTask;

import java.math.BigDecimal;

public class Vehicles {
    public String brand;
    public String model;
    public String year;
    public BigDecimal price;
    public String city;
    public Integer millage;

    public Vehicles(String brand, String model, String year, BigDecimal price, String city, Integer millage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.city = city;
        this.millage = millage;
    }

    public String showInfo() {
        return "\n\nVehicles:" +
                "\n\tBrand= " + brand +
                "\n\tModel= " + model +
                "\n\tYear= " + year +
                "\n\tPrice= " + price + " AZN" +
                "\n\tCity= " + city +
                "\n\tMillage= " + millage + " KM";
    }
}
