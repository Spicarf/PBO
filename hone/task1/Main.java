package hone.task1;
public class Main {
    public static void main(String[] args) {
        Mobil mobil1 = new Mobil("Toyota", "Merah", 2020);
        Mobil mobil2 = new Mobil("Honda", "Biru", 2019);

        System.out.println("Informasi Mobil 1:");
        mobil1.tampilkanInfo();

        System.out.println("\nInformasi Mobil 2:");
        mobil2.tampilkanInfo();
    }
}
