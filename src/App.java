import java.time.LocalDate;
import java.util.Scanner;

public class App {

    public static boolean isLeap(int year) {
        // Check if year is either only divisible by 4 and NOT by 100 OR divisible by 400
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // Safe integer reader that keeps prompting until a valid integer is entered
    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
    }

    public static String getDominicanLetter(int year) {
        // Get value of January 1's weekday (1-7)
        int firstDay = LocalDate.of(year, 1, 1).getDayOfWeek().getValue();

        // If leap year then 2 letters otherwise 1 letter

        if (isLeap(year)) {
            switch (firstDay) {
                case 1:
                    return "GF";
                case 2:
                    return "FE";
                case 3:
                    return "ED";
                case 4:
                    return "DC";
                case 5:
                    return "CB";
                case 6:
                    return "BA";
                default:
                    return "AG";
            }
        }

        else {
            switch (firstDay) {
                case 1:
                    return "G";
                case 2:
                    return "F";
                case 3:
                    return "E";
                case 4:
                    return "D";
                case 5:
                    return "C";
                case 6:
                    return "B";
                default:
                    return "A";
            }
        }
    }

    public static void main(String[] args) throws Exception {
         // Initialize year with dummy value
        int year = -1;
        Scanner sc = new Scanner(System.in);

        while (true) {
            // Keep taking input from user until year is after 1582
            while (year < 1582) {
                year = readInt(sc, "Enter year (after 1582): ");
                if (year < 1582) {
                    System.out.println("Year must be after 1582.");
                }
            }

            System.out.println("The dominican letter for the year " + year + " is " + getDominicanLetter(year) + ".");


            // Ask if user wants more or not
            System.out.print("Wanna try another one? Press q or n to quit and anything else to continue: ");
            String contStr = sc.nextLine().trim().toLowerCase();
            char cont = contStr.isEmpty() ? '\n' : contStr.charAt(0);

            if (cont == 'q' || cont == 'n') {
                break;
            }
            year = -1;
        }

        sc.close();
    }
}