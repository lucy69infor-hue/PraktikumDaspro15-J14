package jobsheet14;
import java.util.Scanner;
public class Percobaan2 {
    public static int hitungPangkat (int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x , y - 1));
        }
    }
    public static void deretHitung (int a, int b){
        System.out.print("Deret hitungan : ");
        for (int i = 1; i <= b; i++) {
            System.out.print(a);

            if (i <= b) {
                System.out.print(" x ");
            }
        }
        System.out.println("1 = " + hitungPangkat(a, b));
    }   
    public static void main (String[]args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Bilangan yang dihitung : ");
        int bilangan = input.nextInt();
        System.out.println("Pangkat : ");
        int pangkat = input.nextInt();
        deretHitung(bilangan, pangkat);
        System.out.println(hitungPangkat(bilangan,pangkat));
        input.close();
    }
}