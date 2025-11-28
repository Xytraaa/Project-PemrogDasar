import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        int n;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Faktorial(n), Input n:");
        n = scanner.nextInt();
        System.out.println("hasil Faktorial :" + Faktorial(n));
        System.out.println("hasil Faktorial :" + FaktorialRekursif(n));
    } // end main
//method rekursif
    public static int FaktorialRekursif(int n) {
        int hasil;
        if (n == 1) {
            hasil = 1;
        } else {
            hasil = FaktorialRekursif(n - 1) * n;
        }
        return hasil;
    }
//methos iteratif
    public static int Faktorial(int n) {
        int hasil = 1;
        for (int i = n; i >= 1; i--) {
            hasil = hasil * i;
        }
        return hasil;
    }
}// end class
