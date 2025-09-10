import java.util.Scanner;

public class Nilai {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nilai (0 - 100): ");
        int nilai = scanner.nextInt();

        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid! Harus antara 0 - 100.");
        } else {
            if (nilai >= 60) {
                System.out.println("Status: Lulus");
            } else {
                System.out.println("Status: Tidak Lulus");
            }

            if (nilai >= 85 && nilai <= 100) {
                System.out.println("Kategori: A");
            } else if (nilai >= 70) {
                System.out.println("Kategori: B");
            } else if (nilai >= 60) {
                System.out.println("Kategori: C");
            } else if (nilai >= 50) {
                System.out.println("Kategori: D");
            } else {
                System.out.println("Kategori: E");
            }
        }
        scanner.close();
    }
}
