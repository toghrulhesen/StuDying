package oop.inheritanceTask;

import java.math.BigDecimal;

public class Truck extends Vehicles {

    public String loadCapacity;
    public String axleCount;

    public Truck(String brand, String model, String year, BigDecimal price, String city, Integer millage, String loadCapacity, String axleCount) {
        super(brand, model, year, price, city, millage);
        this.loadCapacity = loadCapacity;
        this.axleCount = axleCount;
    }

    @Override
    public String showInfo() {
        return super.showInfo()+
                "\n\tLoad Capacity= " + loadCapacity + "Ton" +
                "\n\tAxle Count= " + axleCount;
    }
}
