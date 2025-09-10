import java.util.Scanner;

public class CicilanMotor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga motor (x): ");
        double hargaMotor = sc.nextDouble();

        System.out.print("Masukkan uang muka (y): ");
        double uangMuka = sc.nextDouble();

        System.out.print("Masukkan lama cicilan (z bulan): ");
        int lamaCicilan = sc.nextInt();

        double sisaHarga = hargaMotor - uangMuka;
        double bungaPerBulan = 0.01 * sisaHarga;
        double cicilanPokok = sisaHarga / lamaCicilan;
        double cicilanPerBulan = cicilanPokok + bungaPerBulan;

        System.out.println("Sisa harga : Rp " + sisaHarga);
        System.out.println("Bunga per bulan : Rp " + bungaPerBulan);
        System.out.println("Cicilan pokok per bulan : Rp " + cicilanPokok);
        System.out.println("Cicilan per bulan yang harus dibayar Pak Ali: Rp " + cicilanPerBulan);
    }
}
