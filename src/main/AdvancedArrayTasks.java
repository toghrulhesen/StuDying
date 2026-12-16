package main;

import java.util.Arrays;
import java.util.Scanner;

public class AdvancedArrayTasks {
    public static void main(String[] args) {
        //1) Verilmiş array-i artan (ascending) və azalan (descending) qaydada sırala
        // bu bir az fikirlesdirdi meni qesey sual idi
        int[] arr = {23, 34, 2, 5, 7, 36, 64, 128, 256, 9};

        int temp;
        for (int j = 0; j < arr.length; j++) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[j] > arr[i]) {
                    temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));

        int[] arr2 = {23, 34, 2, 5, 7, 36, 64};
        for (int j = 0; j < arr2.length; j++) {

            for (int i = 0; i < arr2.length; i++) {
                if (arr2[j] < arr2[i]) {
                    temp = arr2[j];
                    arr2[j] = arr2[i];
                    arr2[i] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr2));

        //2) İki indeksdəki elementlərin yerini dəyişilməsi(Swap):
        //İstifadəçidən 2 indeks al və həmin indekslərdəki qiymətlərin yerini dəyiş.

        Scanner sc = new Scanner(System.in);
        int[] arr3 = {23, 34, 2, 5, 7, 36, 64, 128, 256, 9};
        System.out.print("\n\n" + Arrays.toString(arr3) + "\n Bu senin arrayindir iki dene indeks daxil et men " +
                "onlarin yerinni deyisecem\nIndi birincini indeksi  daxil et: ");
        int a = sc.nextInt();
        System.out.print("\nIndide ikinci indeksi alim: ");
        int b = sc.nextInt();

        if(a >= 0 && a < arr3.length &&
                b >= 0 && b < arr3.length){
            int helper;
            helper = arr3[a];
            arr3[a] = arr3[b];
            arr3[b] = helper;

            System.out.println("\nBuda arrayin: " + Arrays.toString(arr3));
        }

        //3) Array-dən yalnız cüt ədədləri saxla, tək ədədləri sil.
        int count = 0;
        int[] arr4 = {23, 34, 2, 5, 7, 36, 64, 128, 0, 256, 9};
        for (int i = 0; i < arr4.length; i++) {
            if (arr4[i] % 2 == 0) {
                temp = arr4[i];
                arr4[i] = arr4[count];
                arr4[count] = temp;
                count++;
            }
        }
        int[] arr5 = new int[count];
        int[] arr6 = new int[count];

        //bunu intellik ozu tovsiye etdi amma yene de dede baba usulunda yazacam
        System.arraycopy(arr4, 0, arr5, 0, count);

        for (int i = 0; i < count; i++) {
            arr6[i] = arr4[i];
        }


        System.out.println(Arrays.toString(arr5));
        System.out.println(Arrays.toString(arr6));
    }
}
