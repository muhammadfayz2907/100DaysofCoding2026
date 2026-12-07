import java.util.Scanner;
public class App {

    static int faktorial(int n) {
        if (n <= 1) {
            return 1;
        }
       
        return n * faktorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka = input.nextInt();
        int hasil = faktorial(angka);
        System.out.println("Faktorial dari " + angka + " adalah: " + hasil);
    }
}
