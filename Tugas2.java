import java.util.Scanner;

public class Tugas2 {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        
        int jarak, harga_bensin=10000;

        System.out.println("Masukkan jarak yang ditempuh:" );
        jarak = input.nextInt();

        double jmlh_liter = jarak/2;
        double total_biaya_bensin = jmlh_liter*harga_bensin;

        System.out.println("Jumlah bensin yang dipakai : " + jmlh_liter);
        System.out.println("Total biaya : " + total_biaya_bensin);

    }
}