import java.util.Scanner;

public class IdentityCardYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long id;

        // Loop to validate input
        // The program will keep asking until the user enters exactly 11 digits
        do {
            System.out.print("Enter the identity card number (11 digits): ");
            id = sc.nextLong();
        } while (id < 10000000000L || id > 99999999999L); 
        // Boolean expression:
        // repeat while the number is smaller than 11 digits OR bigger than 11 digits

        // Arithmetic expression to extract the year
        // Divide by 1,000,000,000 to keep only the first two digits (the year)
        long year = id / 1000000000L;  

        // Conditional statement to check if the year is valid
        if (year >= 0 && year <= 99) {
            System.out.println("The year in the identity card is: " + year);
        } else {
            System.out.println("Invalid number, year could not be extracted.");
        }

        sc.close();
    }
}
