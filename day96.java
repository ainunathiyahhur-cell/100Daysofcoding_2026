public class day96 {

    static int luasPersegi(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        int sisi = 5;

        int luas = luasPersegi(sisi);

        System.out.println("Sisi Persegi: " + sisi);
        System.out.println("Luas Persegi: " + luas);
    }
}