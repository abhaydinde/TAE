import java.util.Scanner;

public class SimpleTempConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature: ");
        if (!sc.hasNextDouble()) {
            System.out.println("Invalid number!");
            return;
        }
        double temp = sc.nextDouble();

        System.out.print("Convert from (C/F): ");
        char from = sc.next().toUpperCase().charAt(0);

        System.out.print("Convert to (C/F): ");
        char to = sc.next().toUpperCase().charAt(0);

        if ((from != 'C' && from != 'F') || (to != 'C' && to != 'F')) {
            System.out.println("Invalid unit!");
            return;
        }

        double result;

        if (from == 'C' && to == 'F') {
            result = (temp * 9 / 5) + 32;
        } else if (from == 'F' && to == 'C') {
            result = (temp - 32) * 5 / 9;
        } else {
            result = temp; // same unit
        }

        System.out.println("Converted temperature: " + result);
        sc.close();
    }
}
