package main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        /*System.out.println("iki deyer daxil et");
        int x = sc.nextInt();
        int y = sc.nextInt();
        sc.nextLine();
        System.out.println("Ne edeceysen (+, -, *, /) ?");
        String a = sc.nextLine();
        switch (a) {
            case "+":
                System.out.println(x + y);
                break;
            case "-":
                System.out.println(x - y);
                break;
            case "*":
                System.out.println(x * y);
                break;
            case "/":
                System.out.println(x / y);
                break;
            default:
                System.out.println();
                break;
        }
        sc.nextLine();
*/


        //task2

        System.out.println("1-12 arasinda ay seç?");
        int q = sc.nextInt();
        switch (q) {
            case 4, 6, 9, 11:
                System.out.println("30 gün var");
                break;
            case 2:
                System.out.println("28 və ya 29 gün var ");
                break;
            case 1, 3, 5, 7, 8, 10, 12:
                System.out.println("31 gün var");
                break;
            default:
                System.out.println("1-12 arasi dedim");
                break;
        }


        //task3

/*        System.out.println("1-12 arasinda ay seç?");
        int q = sc.nextInt();
        switch (q) {
            case 3, 4, 5:
                System.out.println("Yaz ayidir ");
                break;
            case 6, 7, 8:
                System.out.println("Yay");
                break;
            case 9, 10, 11:
                System.out.println("Payiz ");
                break;
            case 12, 1, 2:
                System.out.println("Winter is coming");
                break;
            default:
                System.out.println("1-12 arasi dedim");
                break;
        }*/


        // task 4


/*        System.out.println("Herf daxil et");
        char herf = sc.next().toLowerCase().charAt(0);


        switch (herf) {
            case 'a', 'ı', 'o', 'u' ->
                System.out.println("Qalin saitdir");
            case 'e', 'ə', 'i', 'ö', 'ü' ->
                System.out.println("Ince saitdir ");
            default ->
                System.out.println("samitdir");

        }*/

    }


}
