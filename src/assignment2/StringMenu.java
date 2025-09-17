package assignment2;

import java.util.Scanner;

public class StringMenu {

    public static void charAt(String str, Scanner sc) {
        System.out.println("-----charAt-----");
        System.out.println("Nama : " + str);
        System.out.print("Input : ");
        int idx = sc.nextInt();
        sc.nextLine();
        if (idx >= 0 && idx < str.length()) {
            System.out.println("Hasil : " + str.charAt(idx));
        } else {
            System.out.println("Index di luar jangkauan!");
        }
    }

    public static void length(String str) {
        System.out.println("-----length-----");
        System.out.println("Nama : " + str);
        System.out.println("Hasil : " + str.length());
    }

    public static void substringN(String str, Scanner sc) {
        System.out.println("-----substring(n)-----");
        System.out.println("Nama : " + str);
        System.out.print("Input : ");
        int n = sc.nextInt();
        sc.nextLine();
        if (n >= 0 && n < str.length()) {
            System.out.println("Hasil : " + str.substring(n));
        } else {
            System.out.println("Index di luar jangkauan!");
        }
    }

    public static void substringMN(String str, Scanner sc) {
        System.out.println("-----substring(m,n)-----");
        System.out.println("Nama : " + str);
        System.out.print("Input mulai : ");
        int m = sc.nextInt();
        System.out.print("Input akhir : ");
        int n = sc.nextInt();
        sc.nextLine();
        if (m >= 0 && n <= str.length() && m < n) {
            System.out.println("Hasil : " + str.substring(m, n));
        } else {
            System.out.println("Range tidak valid!");
        }
    }

    public static void contains(String str, Scanner sc) {
        System.out.println("-----contains-----");
        System.out.println("Nama : " + str);
        System.out.print("Input : ");
        String input = sc.nextLine();
        System.out.println("Hasil : " + str.contains(input));
    }

    public static void concat(String str, Scanner sc) {
        System.out.println("-----concat-----");
        System.out.println("Nama : " + str);
        System.out.print("Input : ");
        String tambahan = sc.nextLine();
        System.out.println("Hasil : " + str.concat(tambahan));
    }

    public static void replace(String str, Scanner sc) {
        System.out.println("-----replace-----");
        System.out.println("Nama : " + str);
        System.out.print("Input kata yang diganti : ");
        String target = sc.nextLine();
        System.out.print("Input kata pengganti : ");
        String pengganti = sc.nextLine();
        System.out.println("Hasil : " + str.replace(target, pengganti));
    }

    public static void split(String str, Scanner sc) {
        System.out.println("-----split-----");
        System.out.println("Nama : " + str);
        System.out.print("Input : ");
        String delimiter = sc.nextLine();
        String[] hasil = str.split(delimiter);
        for (String s : hasil) {
            System.out.println("Hasil : " + s);
        }
    }

    public static void lowerCase(String str) {
        System.out.println("-----lowerCase-----");
        System.out.println("Nama : " + str);
        System.out.println("Hasil : " + str.toLowerCase());
    }

    public static void upperCase(String str) {
        System.out.println("-----upperCase-----");
        System.out.println("Nama : " + str);
        System.out.println("Hasil : " + str.toUpperCase());
    }
}
