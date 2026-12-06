package jobsheet14;
import java.util.Scanner;

public class Tugas {

    public static int hitungInput(int[] angka, int a) {
        int isi = 0;
        for (int i = 0; i < a;i++){
        isi += angka[i];
        }
        return isi;
     }

    public static int hitungTotal(int[] angka, int a) {
        if (a == 0) {
            return 0;
        } else {
            return angka[a - 1] + hitungTotal(angka, a - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah Angka yang ingin dihitung: ");
        int perulangan = input.nextInt();

        int[] angka = new int[perulangan];

        for (int i = perulangan; i > 0; i--) {
            System.out.print("Masukkan Nilai ke-" + i + ": ");
            angka[i - 1] = input.nextInt();
        }
        int totalRekursif = hitungTotal(angka, perulangan);
        int totalIteratif = hitungInput(angka, perulangan);

        System.out.println("(Iteratif) Total dari angka yang telah dimasukkan adalah " + totalIteratif);
        System.out.println("(Rekursif) Total dari angka yang telah dimasukkan adalah " + totalRekursif);

        input.close();
    }
}
