package main;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

public class NewArrayTasks {
    public static void main(String[] args) {
/*        //İkinci ən böyük element:
        // Tam ədədlərdən ibarət array verilib. Arrayı sıralamadan ikinci ən böyük elementi tapın.
        int[] arr = {23, 34, 2, 5, 7, 36, 64, 128, 256, 9, 2, 5, 4, 7};
        for (int i = 0; i < 2; i++) {
            int max = arr[i];
            for (int j = i; j < arr.length; j++) {
                if (max < arr[j]) {
                    max = arr[i];
                    arr[i] = arr[j];
                    arr[j] = max;
                }
            }
        }
        System.out.println(arr[1]);

        //Dublikatları silmək:
        // Sıralanmış arraydan təkrarlanan elementləri silin və
        // yalnız unikal elementlərdən ibarət yeni array qaytarın.
        int[] arrs = {7, 7, 27, 27, 20, 7, 36, 26, 7, 5, 2, 4, 5, 7, 7};
        boolean isDuplicate = false;
        int count = 0;
        for (int i = 0; i < arrs.length; i++) {
            for (int j = i + 1; j < arrs.length; j++) {
                if (arrs[i] == arrs[j]) {
                    isDuplicate = true;
                }
            }
            if (isDuplicate) {
                int temp = arrs[i];
                arrs[i] = arrs[count];
                arrs[count] = temp;
                count++;
                isDuplicate = false;
            }
        }
        int[] arrDuplicate = new int[arrs.length - count];
        for (int i = 0; i <= count; i++) {
            arrDuplicate[i] = arrs[i + count];
        }
        System.out.println(Arrays.toString(arrDuplicate));


        //Methodlar
        //İki ədəd qəbul edib onların cəmini qaytaran add(a, b) metodu yazın.
        Scanner sc = new Scanner(System.in);
        System.out.println("iki eded daxil et men toplayacam");
        int a = sc.nextInt();
        System.out.println("ela indi ikincini daxil et");
        int b = sc.nextInt();
        System.out.println(add(a, b));


        //Verilmiş ədədin cüt olub-olmadığını yoxlayan və boolean qaytaran isEven(n) metodu yazın.
        System.out.println("Demenli indi 1 eded daxil et men sene onun cut ya da tek oldugunu deyecem");
        System.out.println(isEven(sc.nextInt()));


        //Üç ədəddən ən böyüyünü qaytaran max(a, b, c) metodu yazın.
        System.out.println("3 eded daxil et en boyuyunu tapacam senin ucun");
        System.out.println("En boyuyu: " + max(sc.nextInt(), sc.nextInt(), sc.nextInt()));*/
        Scanner sc = new Scanner(System.in);
        //Faktorial: n ədədinin faktorialını qaytaran factorial(n) metodunu əvvəl dövrlə, sonra rekursiya ilə yazın.
        System.out.println("bir eded daxil et   ");
        //System.out.println(factorial(sc.nextInt()));
        long fc = factorialRe(sc.nextInt());

        if (fc==0){
            System.out.println("Menfi ededin faktoriali yoxdur");
        }


    }

    static int add(int a, int b) {
        return a + b;
    }

    static boolean isEven(int n) {
        boolean ddqweq = false;
        if (n % 2 == 0) {
            ddqweq = true;
        }
        return ddqweq;
    }

    static int max(int a, int b, int c) {
        if (a > b && a > c) {
            return a;
        } else if (b > a && b > c) {
            return b;
        } else {
            return c;
        }

    }

    static String factorial(int a) {
        if (a < 0) {
            return "Menfi ededin faktoriali yoxdur";
        } else if (a == 0) {
            return "1";
        } else {
            long faktorial = 1;
            for (int i = 1; i <= a; i++) {
                faktorial *= i;
            }
            return String.valueOf(faktorial);
        }

    }

    static long factorialRe(long a) {
        if (a == 0) {
            return 1;
        } else if (a < 0) {
            return 0;
        }
        return a * factorialRe(a - 1);
    }

}
