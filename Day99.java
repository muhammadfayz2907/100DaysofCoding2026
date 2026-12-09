import java.util.Scanner;

public class Day99 {

    static boolean prima(int n) {

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return n > 1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            if (prima(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
