package oop.inheritanceTask;

import java.math.BigDecimal;

public class Car extends Vehicles {
    public String doorCount;
    public String fuelType;
    public String transmission;

    public Car(String brand, String model, String year, BigDecimal price, String city,
               Integer millage, String doorCount, String fuelType, String transmission) {
        super(brand, model, year, price, city, millage);
        this.doorCount = doorCount;
        this.fuelType = fuelType;
        this.transmission = transmission;
    }

    @Override
    public String showInfo() {
        return super.showInfo()+
                "\n\tDoor Count= " + doorCount +
                "\n\tFuel Type= " + fuelType +
                "\n\tTrasnmission= " + transmission;
    }
}
