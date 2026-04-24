import java.util.Scanner;

public class tugas2 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        double angka1;
        double angka2;

        System.out.print("Masukkan angka pertama: ");
        angka1 = input.nextDouble();
        
        System.out.print("Masukkan angka kedua: ");
        angka2 = input.nextDouble();

        // Hitung
        double tambah = angka1 + angka2;
        double kurang = angka1 - angka2;
        double kali = angka1 * angka2;
        double bagi = angka1 / angka2;

        System.out.println("Jika ditambah nilai akhir = " + tambah);
        System.out.println("Jika dikurang nilai akhir = " + kurang);
        System.out.println("Jika dikali nilai akhir = " + kali);
        System.out.println("Jika dibagi nilai akhir = " + bagi);
        
        input.close();
    }
}

// Detail Tugas :
// a. S1
// b. P1
// c. S2