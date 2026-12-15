import java.util.*;

public class electricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double totalRevenue = 0;
        String choice;

        do {
            System.out.print("Enter customer name: ");
            String name = sc.nextLine();

            System.out.print("Enter units consumed: ");
            int units = sc.nextInt();
            sc.nextLine();

            if (units < 0) {
                System.out.println("Invalid units!");
                continue;
            }

            double energyCharge;
            double serviceCharge = 50;
            double surcharge = 0;

            // Progressive tariff calculation
            if (units <= 100) {
                energyCharge = units * 1.5;
            } 
            else if (units <= 200) {
                energyCharge = 150 + (units - 100) * 2.5;
            } 
            else if (units <= 300) {
                energyCharge = 400 + (units - 200) * 4;
            } 
            else {
                energyCharge = 800 + (units - 300) * 6;
            }

            // Surcharge calculation
            if (energyCharge > 1000) {
                surcharge = energyCharge * 0.05;
            }

            double finalBill = energyCharge
                             + serviceCharge
                             + surcharge;

            totalRevenue += finalBill;

            System.out.println("\n----- ELECTRICITY BILL -----");

            System.out.println("Customer: " + name);
            System.out.println("Units: " + units);

            System.out.printf("Energy charge: Rs.%.2f%n", energyCharge);
            System.out.printf("Service charge: Rs.%.2f%n", serviceCharge);
            System.out.printf("Surcharge: Rs.%.2f%n", surcharge);
            System.out.printf("Final bill: Rs.%.2f%n", finalBill);

            System.out.print("\nNext customer? (yes/no): ");
            choice = sc.nextLine();

            if (!choice.equalsIgnoreCase("yes")) {
                break;
            }

        } while (true);

        System.out.printf("\nTotal revenue: Rs.%.2f%n", totalRevenue);

        sc.close();
    }
}