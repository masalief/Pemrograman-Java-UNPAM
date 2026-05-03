import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        // Membuat scanner untuk menangkap input
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Hitung Luas Persegi Panjang ===");

        // Mengambil input panjang
        System.out.print("Masukkan Panjang: ");
        double panjang = input.nextDouble();

        // Mengambil input lebar
        System.out.print("Masukkan Lebar: ");
        double lebar = input.nextDouble();

        // Proses perhitungan (Rumus: L = p * l)
        double luas = panjang * lebar;

        // Menampilkan hasil
        System.out.println("---------------------------------------");
        System.out.println("Hasil Luas adalah: " + luas);
        
        input.close();
    }
}