public class day98 {

static int fibonacci(int n) {
    if (n == 1) {
        return 0;
    } else if (n == 2) {
        return 1;
    } else {
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
public static void main(String[] args) {
    int N = 10;
    System.out.println("Deretan Fibonacci dari 1 sampai " + N + ":");
    for (int i = 1; i <= N; i++) {
        System.out.print(fibonacci(i) + " ");
    }
}

}