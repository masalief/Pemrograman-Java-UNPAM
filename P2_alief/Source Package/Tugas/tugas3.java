import java.util.Scanner;

public class tugas3 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        double salePrice;
        double diskonProduct = 500.0;
        
        System.out.print("Masukkan Sale Price: ");
        salePrice = input.nextDouble();

        if (salePrice >= 1500) {
            System.out.println("Yey.. Anda Mendapat Diskon!");
            // Hitung
        double fixPrice = salePrice - diskonProduct;
        System.out.println("Total Diskon Anda Senilai = " + diskonProduct);
        System.out.println("Silahkan Lakukan Pembayaran Sebesar = " + fixPrice);
        } else {
            System.out.println("Maaf Anda Tidak Mendapat Diskon");
            System.out.println("Silahkan Lakukan Pembayaran Sebesar = " + salePrice);
        }
        
        input.close();
    }
}

// Detail Tugas :
// a. S1
// b. P1
// c. S2