package Q6;

import java.util.Scanner;
import java.time.Year;

public class Q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter birth year: ");
        int birthYear = input.nextInt();

        int age = Year.now().getValue() - birthYear;

        System.out.println("You were born in " + birthYear + " and are " + age + " this year.");
    }
}
