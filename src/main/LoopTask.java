package main;

import java.util.Scanner;

public class LoopTask {
    public static void main(String[] args) {
        //1-dən 20-yə qədər olan bütün ədədləri çap edin. For ile

        for (int i = 1; i < 21; i++)
            System.out.println(i);


        //1-dən 100-ə qədər olan cüt ədədlərin cəmini tapın və ekrana çıxarın.
        int count = 0;
        for (int i = 0; i < 101; i += 2)
            count += i;
        System.out.println("Sum: " + count);

        //1-dən 100-ə qədər olan tək ədədlərin hasilini tapın və ekrana çıxarın.
        //1-100 ededlerin tek ededlerin hasilini yox 1-20 araliqinda hasili hesablayin tek ededler ucun
        int count2 = 1;
        for (int i = 1; i < 20; i += 2)
            count2 *= i;
        System.out.println(count2);

        //10-dan 1-ə qədər ədədləri azalan sırada çap edin. for
        for (int i = 10; i >=1; i--)
            System.out.println(i);


        //1-dən 100-ə qədər olan ədədlərin kvadratları cəmini hesablayın
        int count3=0;
        for (int i = 1; i <= 100; i++)
            count3+=(i*i);
        System.out.println(count3);


        //İstifadəçidən n inputu alınsın və n! hesablansın
        System.out.println("bir eded daxil et   ");
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();

        if(a<0){
            System.out.println("Menfi ededin faktoriali yoxdur");
        }
        else if(a==0 || a==1) {
            System.out.println("0 və 1  ededinin faktoriali= "+1);
        }else  {
            long faktorial=1;
            for (int i = 1; i <=a ; i++) {
                faktorial*=i;
            }
            System.out.println("Faktorial: "+faktorial);
        }


    }
}
