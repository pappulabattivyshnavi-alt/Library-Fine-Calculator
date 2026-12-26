import java.util.Scanner;

public class LibraryFineCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Late Days: ");
        int days = sc.nextInt();

        if (days < 0) {
            System.out.println("Invalid Days");
            sc.close();
            return;
        }

        int fine;

        if (days <= 5) {
            fine = days * 5;
        } else {
            fine = 5 * 5 + (days - 5) * 10;
        }

        System.out.println("\n--- Fine Details ---");
        System.out.println("Student Name: " + name);
        System.out.println("Late Days: " + days);
        System.out.println("Total Fine: Rs." + fine);

        sc.close();
    }
}
