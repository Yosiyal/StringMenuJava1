package assignment2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Nama Anda : ");
        String nama = sc.nextLine();

        int pilihan;
        do {
            System.out.println("\nString anda : " + nama);
            System.out.println("-----------------------------");
            System.out.println("1. charAt");
            System.out.println("2. length");
            System.out.println("3. substring(n)");
            System.out.println("4. substring(m,n)");
            System.out.println("5. contains");
            System.out.println("6. concat");
            System.out.println("7. replace");
            System.out.println("8. split");
            System.out.println("9. lowerCase");
            System.out.println("10. upperCase");
            System.out.println("11. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (pilihan) {
                case 1 -> StringMenu.charAt(nama, sc);
                case 2 -> StringMenu.length(nama);
                case 3 -> StringMenu.substringN(nama, sc);
                case 4 -> StringMenu.substringMN(nama, sc);
                case 5 -> StringMenu.contains(nama, sc);
                case 6 -> StringMenu.concat(nama, sc);
                case 7 -> StringMenu.replace(nama, sc);
                case 8 -> StringMenu.split(nama, sc);
                case 9 -> StringMenu.lowerCase(nama);
                case 10 -> StringMenu.upperCase(nama);
                case 11 -> System.out.println("Program selesai.");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 11);

        sc.close();
    }
}
