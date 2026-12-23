package oop.TurboAz;

import java.math.BigDecimal;

public class Announcement {

    public String name;
    public String model;
    public String releaseDate;
    public String typeOfRoof;
    public String colour;
    public Integer horsePower;
    public Float engine;
    public Integer marching;
    public String city;
    public String gearbox;
    public String gear;
    public Boolean isNew;
    public Byte seats;
    public String status;
    public BigDecimal price;
    public String fuelType;

    public Announcement(String name, String model,
                        String releaseDate, String typeOfRoof,
                        String colour, Integer horsePower, Integer marching,
                        String city, String gearbox, String gear, Boolean isNew,
                        Byte seats, String status, BigDecimal price , Float engine , String fuelType) {
        this.name = name;
        this.model = model;
        this.releaseDate = releaseDate;
        this.typeOfRoof = typeOfRoof;
        this.colour = colour;
        this.horsePower = horsePower;
        this.marching = marching;
        this.city = city;
        this.gearbox = gearbox;
        this.gear = gear;
        this.isNew = isNew;
        this.seats = seats;
        this.status = status;
        this.price = price;
        this.engine = engine;
        this.fuelType=fuelType;
    }

    @Override
    public String toString() {
        return "Car Details:" +
                "\n\tName= " + name +
                "\n\tModel= " + model +
                "\n\tRelease Date= " + releaseDate +
                "\n\tType of Roof= " + typeOfRoof +
                "\n\tColour= " + colour +
                "\n\tMühərrik= "+engine+" L / "+ horsePower+"a.g. / "+fuelType+
                "\n\tMarching= " + marching +" KM"+
                "\n\tCity= " + city +
                "\n\tGearbox= " + gearbox +
                "\n\tGear= " + gear +
                "\n\tIs New= " + isNew +
                "\n\tSeats= " + seats +
                "\n\tStatus= " + status+
                "\n\tQiymeti= "+price+" AZN";

    }
}
