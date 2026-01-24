import java.util.Scanner;

public class video11Typecasting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // half of a number.
        int x = sc.nextInt();
        double y = (double) x;
        System.out.println(y / 2);
        // Opposite
        double a = sc.nextDouble();
        int b = (int) a;
        System.out.println(b);

    }

}
