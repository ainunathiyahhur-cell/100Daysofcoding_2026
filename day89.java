import java.util.Scanner;

public class day89 {

    static int luasPersegiPanjang(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int panjang = input.nextInt();

        System.out.print("Masukkan lebar: ");
        int lebar = input.nextInt();

        int hasil = luasPersegiPanjang(panjang, lebar);

        System.out.println("Luas persegi panjang = " + hasil);
    }
}