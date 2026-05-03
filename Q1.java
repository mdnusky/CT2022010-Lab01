package Q1;

public class Q1 {
    public static void main(String[] args) {

        double A = 2, B = 3, C = 4;
        double X = 5, Y = 2;
        double r = 7;

        // a. √(B² + 4AC)
        double resultA = Math.sqrt(B * B + 4 * A * C);

        // b. √(X + 4Y³)
        double resultB = Math.sqrt(X + 4 * Math.pow(Y, 3));

        // c. cube root of (X * Y)
        double resultC = Math.cbrt(X * Y);

        // d. area of circle
        double area = Math.PI * r * r;

        System.out.println("Result A: " + resultA);
        System.out.println("Result B: " + resultB);
        System.out.println("Result C: " + resultC);
        System.out.println("Area: " + area);
    }
}