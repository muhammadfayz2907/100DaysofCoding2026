public class App {
   
    public static int tambah(int a, int b) {
        return a + b;
    }

    public static int kurang(int a, int b) {
        return a - b;
    }

    public static int kali(int a, int b) {
        return a * b;
    }

    public static int bagi(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        int angka1 = 67;
        int angka2 = 5;
        System.out.println("Angka 1: " + angka1 + ", Angka 2: " + angka2);
        System.out.println();
        
        System.out.println("Penjumlahan : " + tambah(angka1, angka2));
        System.out.println("Pengurangan : " + kurang(angka1, angka2));
        System.out.println("Perkalian   : " + kali(angka1, angka2));
        System.out.println("Pembagian   : " + bagi(angka1, angka2));
    }
}
