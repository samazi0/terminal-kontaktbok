import java.util.Scanner;
import models.Contact;

public class Main {
    Scanner input = new Scanner(System.in);

    void main() {
        boolean running = true;

        while (running) {
            showMenu();
            int menuChoice = input.nextInt();
            input.nextLine();

            switch (menuChoice) {
                case 1 -> createContact();
                case 2 -> IO.println("Val 2");
                case 0 -> {
                    IO.println("Val 0 - Tack och hejdå!");
                    running = false;
                }
                default -> IO.println("Okänt menyval: " + menuChoice);
            }

            if (running) {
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

    void createContact() {
        IO.print("\033[H\033[2J");
        IO.println("=== Skapa en ny kontakt ===");
        IO.print("Namn: ");
        String name = input.nextLine();
        IO.print("E-post: ");
        String email = input.nextLine();
        IO.print("Telefonnummer: ");
        String phoneNumber = input.nextLine();

        Contact contact = new Contact(name, email, phoneNumber);
        // Add (concat/push) the new contact object to an Array for storage
        IO.println("Ny kontakt skapad!");
        IO.println("Namn: " + contact.getName() + ", E-post: " + contact.getEmail() + ", Telefonnummer: " + contact.getPhoneNumber());
    }
}
