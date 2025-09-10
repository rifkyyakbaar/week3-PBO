import java.util.Scanner;

public class Kalkulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Operasi operasi = new Operasi();

        System.out.println("=== Program Kalkulator");

        System.out.print("Masukkan angka pertama: ");
        int a = scanner.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = scanner.nextInt();

        System.out.println("\nPilih operasi:");
        System.out.println("1. Tambah");
        System.out.println("2. Kali");
        System.out.println("3. Bagi");
        System.out.print("Pilihan Anda: ");
        int pilihan = scanner.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println(a + " + " + b + " = " + operasi.tambah(a, b));
                break;
            case 2:
                System.out.println(a + " * " + b + " = " + operasi.kali(a, b));
                break;
            case 3:
                System.out.println(a + " / " + b + " = " + operasi.bagi(a, b));
                break;
            default:
                System.out.println("Pilihan tidak valid");
        }

        scanner.close();
    }
}
