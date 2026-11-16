import java.util.Scanner;

public class Main {
    void main() {
        Scanner input = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            showMenu();
            int menuChoice = input.nextInt();
            input.nextLine();

            switch (menuChoice) {
                case 1 -> IO.println("Val 1");
                case 2 -> IO.println("Val 2");
                case 0 -> {
                    IO.println("Val 0 - Tack och hejdå!");
                    isRunning = false;
                }
                default -> IO.println("Okänt menyval: " + menuChoice);
            }

            if (isRunning) {
                IO.print("Tryck ENTER för att fortsätta...");
                input.nextLine();
            }
        }
    }

    void showMenu() {
        IO.print("\033[H\033[2J");
        IO.println("=== Kontaktbok ===");
        IO.println("1. Skapa en ny kontakt");
        IO.println("2. Visa alla kontakter");
        IO.println("0. Avsluta");
        IO.print("Val: ");
    }
}
