package jobsheet14;
import java.util.Scanner;

public class Percobaan3 {
    public static double hitungLaba (double saldo,int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("jumlah saldo awal : ");
        double saldoAwal = input.nextInt();
        System.out.println("Lamanya Investasi (Tahun) : ");
        int tahun = input.nextInt();
        System.out.println("Banyak saldo setelah " + tahun + " tahun adalah ");
        System.out.println(hitungLaba(saldoAwal, tahun));
        input.close();
    }
}