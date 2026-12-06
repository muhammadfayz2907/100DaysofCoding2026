import java.util.Scanner;
public class Day96{

    public static int Luas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi persegi: ");
        int sisi = input.nextInt();

        int hasil = Luas(sisi);
        System.out.println("Luas persegi adalah: " + hasil);
        
      
    }
}
