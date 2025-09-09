import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println("Program Cek nilai");
            Scanner scanner = new Scanner(System.in);
            System.out.print("Masukkan nilai: ");
            int nilai = scanner.nextInt();
            Penilaian penilaian = new Penilaian();
            String status = penilaian.status(nilai);
            String hasil = penilaian.cekNilai(nilai);
            System.out.println("Status: " + status + " dengan peringkat: " + hasil);
            System.out.println();
        }
    }
}
