public class Kalkulator{
    public int tambah(int a, int b){
        return a + b;
    }
    public int kurang(int a, int b){
        return a - b;
    }
    public int kali(int a, int b){
        return a * b;
    }
    public int bagi(int a, int b){
        if(b == 0){
            System.out.println("Error: Pembagian dengan nol");
            return 0;
        }
        return a / b;
    }
    public int operasi(int a, int b, int operator){
        switch(operator){
            case 1:
                return tambah(a, b);
            case 2:
                return kurang(a, b);
            case 3:
                return kali(a, b);
            case 4:
                return bagi(a, b);
            default:
                System.out.println("Operator tidak valid");
                return 0;
        }
    }
}