import java.util.Scanner;
public class Main {
	
	public static void main(String[] args)throws InterruptedException {
		Scanner sc = new Scanner(System.in);
 
 // --- BIG CALCULATOR LOADING SCREEN ---
        String calculatorTitle =
                "\n\n" +
                "  ██████╗ █████╗ ██╗      █████╗  ██████╗██╗   ██╗██╗      █████╗ ████████╗ ██████╗ ██████╗ \n" +
                " ██╔════╝██╔══██╗██║     ██╔══██╗██╔════╝██║   ██║██║     ██╔══██╗╚══██╔══╝██╔═══██╗██╔══██╗\n" +
                " ██║     ███████║██║     ███████║██║     ██║   ██║██║     ███████║   ██║   ██║   ██║██████╔╝\n" +
                " ██║     ██╔══██║██║     ██╔══██║██║     ██║   ██║██║     ██╔══██║   ██║   ██║   ██║██╔══██╗\n" +
                " ╚██████╗██║  ██║███████╗██║  ██║╚██████╗╚██████╔╝███████╗██║  ██║   ██║   ╚██████╔╝██║  ██║\n" +
                "  ╚═════╝╚═╝  ╚═╝╚══════╝╚═╝  ╚═╝ ╚═════╝ ╚═════╝ ╚══════╝╚═╝  ╚═╝   ╚═╝    ╚═════╝ ╚═╝  ╚═╝\n\n";

        System.out.println(calculatorTitle);
        System.out.print("Loading");

        // --- LOADING ANIMATION ---
        for (int i = 0; i < 10; i++) {
            System.out.print(".");
            Thread.sleep(300);
        }

        // Clear screen
        System.out.print("\033[H\033[2J");
        System.out.flush();

        // --- WELCOME SCREEN ---
        String welcome =
                "\n\n" +
                " ██╗    ██╗███████╗██╗      ██████╗ ██████╗ ███╗   ███╗███████╗\n" +
                " ██║    ██║██╔════╝██║     ██╔════╝██╔═══██╗████╗ ████║██╔════╝\n" +
                " ██║ █╗ ██║█████╗  ██║     ██║     ██║   ██║██╔████╔██║█████╗  \n" +
                " ██║███╗██║██╔══╝  ██║     ██║     ██║   ██║██║╚██╔╝██║██╔══╝  \n" +
                " ╚███╔███╔╝███████╗███████╗╚██████╗╚██████╔╝██║ ╚═╝ ██║███████╗\n" +
                "  ╚══╝╚══╝ ╚══════╝╚══════╝ ╚═════╝ ╚═════╝ ╚═╝     ╚═╝╚══════╝\n";

        System.out.println(welcome);
        Thread.sleep(1000);

        int choice;

        // --- MAIN MENU LOOP ---
        do {
            System.out.println("\n============================");
            System.out.println("         MAIN MENU          ");
            System.out.println("============================");
            System.out.println("[1] Start Calculator");
            System.out.println("[2] Conversion (cm, mm, m)");
            System.out.println("[3] About Us");
            System.out.println("[4] Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    calculator(sc);
                    break;
                case 2:
                    conversion(sc);
                    break;
                case 3:
                    aboutUs();
                    break;
                case 4:
                    thankYou();
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);
    }

    // --- CALCULATOR FUNCTION ---
    static void calculator(Scanner sc) {
        System.out.println("\n--- SIMPLE CALCULATOR ---");
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        double result = 0;
        boolean valid = true;

        switch (op) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/':
                if (num2 != 0) result = num1 / num2;
                else {
                    System.out.println("Cannot divide by zero!");
                    valid = false;
                }
                break;
            default:
                System.out.println("Invalid operator!");
                valid = false;
        }

        if (valid)
            System.out.println("Result: " + result);

        System.out.println("\nPress Enter to return to menu...");
        sc.nextLine(); // consume leftover
        sc.nextLine(); // wait for Enter
    }

    // --- CONVERSION FUNCTION ---
    static void conversion(Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- UNIT CONVERSION ---");
            System.out.println("[1] mm → cm");
            System.out.println("[2] cm → m");
            System.out.println("[3] m → cm");
            System.out.println("[4] cm → mm");
            System.out.println("[5] m → mm");
            System.out.println("[6] mm → m");
            System.out.println("[7] Back to Main Menu");
            System.out.print("Choose conversion: ");
            choice = sc.nextInt();

            double input, result;
            switch (choice) {
                case 1:
                    System.out.print("Enter millimeters: ");

input = sc.nextDouble();
                    result = input / 1000;
                    System.out.println("Result: " + result + " m");
                    break;
                case 7:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

            if (choice != 7) {
                System.out.println("\nPress Enter to continue...");
                sc.nextLine();
                sc.nextLine();
            }
        } while (choice != 7);
    }

    // --- ABOUT US FUNCTION ---
    static void aboutUs() {
        System.out.println("\n--- ABOUT US ---");
        System.out.println("This program was created as a Java project and demonstration by: ");
        
     System.out.println("==================");
     System.out.println("Tadeo,Tulipat, Hanz");
     System.out.println("==================");
     System.out.println("\nPress Enter to return to menu...");
        try { System.in.read(); } catch (Exception e) {}
    }

    // --- THANK YOU SCREEN ---
    static void thankYou() throws InterruptedException {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        String thankYou =
                "\n\n" +
                " ████████╗██╗  ██╗ █████╗ ███╗   ██╗██╗  ██╗    ██╗   ██╗ ██████╗ ██╗   ██╗\n" +
                " ╚══██╔══╝██║  ██║██╔══██╗████╗  ██║██║ ██╔╝    ██║   ██║██╔═══██╗██║   ██║\n" +
                "    ██║   ███████║███████║██╔██╗ ██║█████╔╝     ██║   ██║██║   ██║██║   ██║\n" +
                "    ██║   ██╔══██║██╔══██║██║╚██╗██║██╔═██╗     ██║   ██║██║   ██║██║   ██║\n" +
                "    ██║   ██║  ██║██║  ██║██║ ╚████║██║  ██╗    ╚██████╔╝╚██████╔╝╚██████╔╝\n" +
                "    ╚═╝   ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═══╝╚═╝  ╚═╝     ╚═════╝  ╚═════╝  ╚═════╝ \n";
        System.out.println(thankYou);
        Thread.sleep(1200);
        System.out.println("\nGoodbye!");
    }
}