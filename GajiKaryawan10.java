import java.util.Scanner;

public class GajiKaryawan10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int gajipokok;
        double bonus;
        int totalGaji;
        double tunjTransp = 600000;
        double tunjMkn = 400000;

        System.out.print("Masukkan gaji pokok: ");
        gajipokok = sc.nextInt();

        bonus = 0.5 * gajipokok;
        totalGaji = (int) (gajipokok + tunjTransp + tunjMkn + bonus - (0.1 * gajipokok));

        System.out.println("Bonus bulanan anda adalah Rp. " + bonus);
        System.out.println("Gaji yang diterima adalah Rp. " + totalGaji);

        // sc.close();
    }
}
