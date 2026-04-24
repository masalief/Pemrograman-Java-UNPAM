import java.util.Scanner;

public class tugas1 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        double angka1;
        double angka2;

        System.out.print("Masukkan angka pertama: ");
        angka1 = input.nextDouble();
        
        System.out.print("Masukkan angka kedua: ");
        angka2 = input.nextDouble();

        double hasil = angka1 + angka2;

        System.out.println("Hasil penjumlahannya adalah: " + hasil);
        
        input.close();
    }
}

// Detail Tugas :
// a. S1
// b. P1
// c. S2