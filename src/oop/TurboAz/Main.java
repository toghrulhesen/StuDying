package oop.TurboAz;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Announcement koenigseggRegera = new Announcement(
                "Koenigsegg", "Regera", "2021", "Roadster",
                "Ağ", 1100, 6717, "Xaricden gelir", "Avtomat",
                "Arxa", false, (byte) 2, "Vuruğu yoxdur, rənglənməyib", new BigDecimal(6_120_000),
                5.0F , "Benzin"
        );
        Announcement bugattiChironPurSport = new Announcement(
                "Bugatti", "Pur Sport", "2023", "Kupe",
                "Qara", 1500, 10139, "Xaricden gelir", "Avtomat(Robot)",
                "Tam", false, (byte) 2, "Vuruğu yoxdur, rənglənməyib", new BigDecimal(8_160_000),
                8.0F , "Hibrid"
        );
        Announcement ferrari812 = new Announcement(
                "Ferrari", "812", "2022", "Kupe",
                "Ağ", 830, 1193, "Xaricden gelir", "Avtomat(Robot)",
                "Arxa", false, (byte) 2, "Vuruğu yoxdur, rənglənməyib", new BigDecimal(5_780_000) ,
                6.5F, "Benzin"
        );


        System.out.println("Hansi masini gormek isterdin ?\n" +
                "1.Koenigsegg\n2.Bugatti\n3.Ferrari");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        switch (a) {
            case 1:
                System.out.println(koenigseggRegera);
                break;
            case 2:
                System.out.println(bugattiChironPurSport);
                break;
            case 3:
                System.out.println(ferrari812);
                break;
            default:
                System.out.println("1-2-3 arasinda secim etmeli idiniz");
                break;
        }
    }
}
