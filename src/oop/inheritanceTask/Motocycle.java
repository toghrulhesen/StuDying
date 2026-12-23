package oop.inheritanceTask;

import java.math.BigDecimal;

public class Motocycle extends Vehicles {
    public String engineVolume;
    public Boolean hasBox;

    public Motocycle(String brand, String model, String year, BigDecimal price, String city, Integer millage, String engineVolume, Boolean hasBox) {
        super(brand, model, year, price, city, millage);
        this.engineVolume = engineVolume;
        this.hasBox = hasBox;
    }

    @Override
    public String showInfo() {
        return super.showInfo()+
                "\n\tEngine Volume= " + engineVolume + "cc" +
                "\n\tHas Box= " + hasBox;
    }
}
