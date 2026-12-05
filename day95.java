public class day95 {

    static int penjumlahan(int a, int b) {
        return a + b;
    }

    static int pengurangan(int a, int b) {
        return a - b;
    }

    static int perkalian(int a, int b) {
        return a * b;
    }

    static double pembagian(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {

        int angka1 = 20;
        int angka2 = 5;

        System.out.println("Angka pertama : " + angka1);
        System.out.println("Angka kedua   : " + angka2);

        System.out.println("Penjumlahan   : " + penjumlahan(angka1, angka2));
        System.out.println("Pengurangan   : " + pengurangan(angka1, angka2));
        System.out.println("Perkalian     : " + perkalian(angka1, angka2));
        System.out.println("Pembagian     : " + pembagian(angka1, angka2));
    }
}