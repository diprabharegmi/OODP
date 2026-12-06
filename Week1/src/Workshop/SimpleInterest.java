package Workshop;
import java.util.Scanner;

public class SimpleInterest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double p = input.nextDouble();

        System.out.print("Enter rate of interest: ");
        double r = input.nextDouble();

        System.out.print("Enter time period: ");
        double t = input.nextDouble();

        double interest = (p * r * t) / 100;

        System.out.println("Simple Interest = " + interest);

        input.close();
    }
}


