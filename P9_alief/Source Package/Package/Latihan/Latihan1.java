// Kita hilangkan 'abstract' pada class pembungkus agar bisa dijalankan
public class Latihan1 {

    // Inner Abstract Class
    abstract class LivingThing {
        public void breath() {
            System.out.println("Bernafas melalui hidung.");
        }

        public void eat() {
            System.out.println("Makan melalui mulut.");
        }

        public abstract void walk();
    }

    // Inner Class Human
    class Human extends LivingThing {
        @Override
        public void walk() {
            System.out.println("Berjalan dengan 2 kaki.");
        }
    }

    // TAMBAHKAN MAIN METHOD DI SINI
    public static void main(String[] args) {
        // Karena Human adalah inner class dari Latihan1, 
        // kita perlu membuat objek Latihan1 terlebih dahulu
        Latihan1 program = new Latihan1();
        
        // Baru kita bisa membuat objek Human
        Human orang = program.new Human();

        // Memanggil method
        orang.breath();
        orang.eat();
        orang.walk();
    }
}