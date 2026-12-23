package oop.inheritanceTask;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Car audiQ5Sportback = new Car("Audi", "Q5 Sportback", "2026", new BigDecimal(127_999),
                "Baku", 0, "4", "Benzin", "Avtomar(Robot)");

        Car mercedesG63AMG = new Car("Mercedes", "G63 AMG", "2013", new BigDecimal(105_000),
                "Baku", 154_000, "4", "Benzin", "Avtomar(AT)");

        Motocycle bmwF900XR = new Motocycle("BMW", "F900XR", "2026", new BigDecimal(31_228), "Baku",
                0, "900", false);

        Motocycle kawasakiNinja650 = new Motocycle("Kawasaki", "Ninja 650", "2026", new BigDecimal(19_908),
                "Baku", 0, "649", false);

        ElectricCar teslaModelS = new ElectricCar("Tesla", "Model S", "2021", new BigDecimal(67_000),
                "Baku", 40_000, "4", "Elektro", "Avtomat(Reduktor)",
                "100", "637");

        ElectricCar teslaCybertruck = new ElectricCar("Tesla", "Cybertruck", "2024", new BigDecimal(139_599),
                "Baku", 5_500, "4", "Elektro", "Avtomat(Reduktor)",
                "173", "515");


        Vehicles[] objs = {audiQ5Sportback, mercedesG63AMG, bmwF900XR, kawasakiNinja650, teslaCybertruck, teslaModelS};

        for (Vehicles obj : objs) {
            System.out.println(obj.showInfo());
        }

    }
}
