package main;

import java.util.Scanner;

public class StringTasks {
    public static void main(String[] args) {
        //String tapşırıqları
        //Böyük hərflə çap:
        // İstifadəçidən söz alın və onu tam böyük hərflərlə çap edin. (Məsələn, "salam" → "SALAM")

        System.out.print("Write something: ");
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        System.out.println(word.toUpperCase());

        //Simvolun sayı:
        // Verilmiş sözdə müəyyən bir simvolun (məsələn, 'a') neçə dəfə işləndiyini tapın.
        {

            char[] wordC = word.toCharArray();
            System.out.print("Hansi herfi axdarirsan ? ");
            char a = sc.next().charAt(0);
            int count = 0;
            for (char c : wordC) {
                if (a == c) {
                    count++;
                }
            }
            System.out.println(a + " simvolu " + count + " defe islenib");
        }
        sc.nextLine();
        //İki sözü birləşdirmək:
        // İki söz alın, onları arasında boşluq qoyaraq birləşdirib çap edin.
        // (Məsələn, "Salam" və "Dünya" → "Salam Dünya")
        {
            System.out.println("2 soz yaz");
            String soz1 = sc.nextLine();
            String soz2 = sc.nextLine();
            System.out.println(soz1 + " " + soz2);
        }
        //Anagram yoxlaması:
        // İki söz verilib. Onların anagram olub-olmadığını yoxlayın. (Məsələn, "listen" və "silent" → true)
        {
            System.out.println("Zəhmət olmasa 1-ci sözü daxil edin");
            char[] a = sc.nextLine().toCharArray();

            System.out.println("Zəhmət olmasa 2-ci sözü daxil edin");
            char[] b = sc.nextLine().toCharArray();

            int count;

            if (b.length == a.length) {
                for (int i = 0; i < a.length; i++) {
                    count = 0;

                    for (int j = 0; j < b.length; j++) {
                        if (a[i] == b[j]) {
                            count++;
                        }
                    }

                    if (count == 0) {
                        System.out.println("Anaqram deyil, hərf uyğunsuzluğu var");
                        return;
                    }
                }

                System.out.println("Anaqram sözdür");
            } else {
                System.out.println("Bunlar anaqram söz ola bilməz, çünki hərf sayları eyni deyil");
            }
        }

        //Ən uzun söz:
        // Boşluqlarla ayrılmış cümlədən ən uzun sözü tapın.
        // (Məsələn, "Bu gün hava çox gözəldir" → "gözəldir")
        {
            System.out.println("bir cumle yaz");
            String longestWord = sc.nextLine();
            String[] words = longestWord.split(" ");
            longestWord=words[0];
            for (int i = 1; i < words.length; i++) {
                if (longestWord.length()<words[i].length()) {
                    longestWord=words[i];
                }
            }
            System.out.println(longestWord);


        }


        //Simvolların tezliyi:
        // Verilmiş sözdə hər simvolun neçə dəfə işləndiyini çap edin.
        // (Məsələn, "banana" → b=1, a=3, n=2)

        {

            char[] wordc = word.toLowerCase().toCharArray();
            int count;
            boolean isDuplicate;
            for (int i = 0; i < wordc.length; i++) {
                isDuplicate = false;
                count = 0;
                for (int j = i-1; j >= 0; j--) {
                    if (wordc[i] == wordc[j]) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (!isDuplicate) {
                    for (char c : wordc) {
                        if (wordc[i] == c) {
                            count++;
                        }
                    }
                    System.out.println(wordc[i] + " = " + count);

                }

            }

        }
    }
}
