public class Operasi {
    
    public int tambah(int a, int b) {
        return a + b;
    }

    // Fungsi kali
    public int kali(int a, int b) {
        return a * b;
    }

    // Fungsi bagi
    public double bagi(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Pembagian dengan nol tidak diperbolehkan!");
            return 0;
        }
        return (double) a / b;
    }
}
