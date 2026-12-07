public class day97 {
    static int faktorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * faktorial(n - 1);
        }
    }
    public static void main(String[] args) {
        int angka = 5;
        System.out.println("Angka: " + angka);
        System.out.println("Hasil Faktorial: " + faktorial(angka));
    }
}