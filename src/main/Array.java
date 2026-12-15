package main;

import java.util.Arrays;
import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        //1) 10 ölçülü array yarat, elementlərini ekrana çap et.
        int[] arr = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        System.out.println("Tekde output: " + Arrays.toString(arr));
        //or
        System.out.print("enhanced for ile 'foreach' ");
        for (int i : arr) {
            System.out.print(" " + i);
        }
        //orr
        System.out.print("\nBildiyimiz dede baba üsulu for ile ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" " + arr[i]);
        }


        //2) Arrayin bütün elementlərinin cəmini və ədədi ortasını tap.
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("\nCem: " + sum + "\n"+(float)sum/arr.length);

        //3) Arrayin neçə cüt, neçə tək elementi olduğunu tap.
        int cut=0;
        int tek=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0){
                cut++;
            }else{
                tek++;
            }
        }
        System.out.println("Cüt: "+cut+"\nTek: "+tek);


        //4) Arrayin ən böyük və ən kiçik elementini tap.
        int max=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("En boyuk element: "+max);
        int min=arr[0];
        for (int i = 0; i < arr.length; i++) {

            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("En kicik element: "+min);


        //5) Arrayin elementlərini sondan əvvələ doğru çap et.

        for (int i = arr.length-1; i>=0 ; i--) {
            System.out.println(arr[i]);
        }

        //6) İstifadəçi bir ədəd daxil edir. Bu ədəd arraydadırsa indeksini, yoxdursa "Tapılmadı" yaz.

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        boolean sa;
        for (int i = 0; i < arr.length; i++) {
            if(a==arr[i]){
                System.out.println("Eded arrayin "+i+". indeksindedir");
                break;
            }else if (i==arr.length-1){
                System.out.println("Tapilmadi");
            }
        }
    }
}
