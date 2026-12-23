package oop.inheritanceTask;

import java.math.BigDecimal;

public class ElectricCar extends Car{

    public String batterdCapacity;
    public String range;


    public ElectricCar(String brand, String model, String year, BigDecimal price, String city, Integer millage,
                       String doorCount, String fuelType, String transmission, String batterdCapacity, String range) {
        super(brand, model, year, price, city, millage, doorCount, fuelType, transmission);
        this.batterdCapacity = batterdCapacity;
        this.range = range;
    }

    @Override
    public String showInfo() {
        return super.showInfo() +
                "\n\tBattery Capacity= " + batterdCapacity +" kWh"+
                "\n\tRange= "+range+" KM";
    }
}
