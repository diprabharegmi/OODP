package Workshop;
import java.util.Scanner;

public class TotalCost {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        System.out.print("Enter price per item: ");
        double price = input.nextDouble();

        double totalCost = quantity * price;

        System.out.println("Total cost = Rs. " + totalCost);

        input.close();
    }
}


