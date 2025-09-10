import java.util.Scanner;

public class parkir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalBiaya = 0;
        int biayaMotor = 2000;
        int biayaMobil = 5000;

        System.out.print("Masukkan jumlah hari masuk kampus: ");
        int jumlahHari = input.nextInt();
        input.nextLine(); 

        for (int i = 1; i <= jumlahHari; i++) {
            System.out.print("Hari ke-" + i + " (motor/mobil): ");
            String kendaraan = input.nextLine().toLowerCase();

            if (kendaraan.equals("motor")) {
                totalBiaya += biayaMotor;
            } else if (kendaraan.equals("mobil")) {
                totalBiaya += biayaMobil;
            } else {
                System.out.println("Input tidak valid! Hitung 0 untuk hari ini.");
            }
        }

        System.out.println("Total biaya parkir: Rp" + totalBiaya);

        input.close();
    }
}
