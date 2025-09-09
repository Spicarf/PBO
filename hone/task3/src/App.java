import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.out.println("Kalkulator");
        Kalkulator kalkulator = new Kalkulator();
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();
        System.out.println("Pilih operator: ");
        System.out.println("1. + (tambah)");
        System.out.println("2. - (kurang)");
        System.out.println("3. * (kali)");
        System.out.println("4. / (bagi)");
        System.out.print("Masukkan operator: ");
        int operator = input.nextInt();
        int hasil = kalkulator.operasi(a, b, operator);
        System.out.println("Hasil: " + hasil);
    }
}
