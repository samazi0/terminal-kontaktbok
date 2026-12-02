import java.util.ArrayList;
import java.util.Scanner;
import models.Contact;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {
    Scanner input = new Scanner(System.in);
    ArrayList<Contact> contacts = new ArrayList<>();

    // Related to loading and saving to JSON file
    Path file = Path.of("contacts.json");
    Gson gson = new GsonBuilder().setPrettyPrinting().create();

    void main() {
        boolean running = true;

        loadContacts();

        while (running) {
            showMenu();
            String menuChoice = input.nextLine().strip();

            switch (menuChoice) {
                case "1" -> createContact();
                case "2" -> showContacts();
                case "0" -> {
                    IO.println("Tack och hejdå!");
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
        contacts.add(contact);
        saveContacts();

        IO.println("Ny kontakt skapad!");
        IO.println("Namn: " + contact.getName() + ", E-post: " + contact.getEmail() + ", Telefonnummer: " + contact.getPhoneNumber());
    }

    void showContacts() {
        boolean running = true;

        while (running) {
            IO.print("\033[H\033[2J");
            IO.println("=== Alla dina kontakter ===");

            if (contacts.isEmpty()) {
                IO.println("Du har inga kontakter");
                return;
            }

            for (int i = 0; i < contacts.size(); i++) {
                Contact contact = contacts.get(i);
                IO.println((i + 1) + ". " + contact.getName());
            }

            IO.println("");
            IO.println("Skriv index siffran på en specifik kontakt för att se alla dess detaljer");
            IO.println("Välj 0 för att gå tillbaka till huvudmeny...");
            IO.print("Val: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 0) {
                return;
            }

            Contact contact = contacts.get(choice - 1);
            showContactDetails(contact);
        }
    }

    void showContactDetails(Contact contact) {
        boolean running = true;

        while (running) {
            IO.print("\033[H\033[2J");
            IO.println(contact.getName() + " | " + contact.getEmail() + " | " + contact.getPhoneNumber());
            IO.println("");

            IO.println("1. Redigera/ändra namn");
            IO.println("2. Redigera/ändra E-post");
            IO.println("3. Redigera/ändra Telefonnummer");
            IO.println("4. Ta bort (radera) kontakt");
            IO.println("0. Gå tillbaka till alla kontakter");
            IO.print("Val: ");

            int menuChoice = input.nextInt();
            input.nextLine();

            switch (menuChoice) {
                case 1 -> editContact(contact, "name");
                case 2 -> editContact(contact, "email");
                case 3 -> editContact(contact, "phoneNumber");
                case 4 -> {
                    removeContact(contact);
                    if (!contacts.contains(contact)) {
                        running = false;
                    }
                }
                case 0 -> running = false;
                default -> IO.println("Okänt menyval: " + menuChoice);
            }

            if (running) {
                IO.print("Tryck ENTER för att fortsätta...");
                input.nextLine();
            }
        }
    }

    void removeContact(Contact contact) {
        while (true) {
            IO.print("\033[H\033[2J");
            IO.println(contact.getName() + " | " + contact.getEmail() + " | " + contact.getPhoneNumber());

            IO.print("Är du säker på att du vill ta bort den här kontakten? (ja/nej): ");
            String answer = input.nextLine();

            if (answer.equalsIgnoreCase("ja")) {
                // Remove the contact
                contacts.remove(contact);
                saveContacts();
                IO.println("");
                IO.println("Kontakten är nu borttagen!");
                IO.println("Tryck ENTER för att fortsätta...");
                input.nextLine();
                break;
            } else if (answer.equalsIgnoreCase("nej")) {
                // Cancel removing of contact
                IO.println("Du har valt att inte ta bort kontakten");
                break;
            } else {
                // Unknown choice
                IO.println("Okänt val: " + answer);
                IO.println("Tryck ENTER för att försöka igen...");
                input.nextLine();
            }
        }
    }

    void editContact(Contact contact, String editType) {
        IO.print("\033[H\033[2J");

        switch (editType) {
            case "name" -> {
                IO.println("Nuvarande namn: " + contact.getName());
                IO.print("Ändra/Byt namn till: ");
                String updatedName = input.nextLine();
                contact.setName(updatedName);
                IO.println("Namn har nu ändrats!");
            }
            case "email" -> {
                IO.println("Nuvarande e-post: " + contact.getEmail());
                IO.print("Ändra/Byt e-post till: ");
                String updatedEmail = input.nextLine();
                contact.setEmail(updatedEmail);
                IO.println("E-post har nu ändrats!");
            }
            case "phoneNumber" -> {
                IO.println("Nuvarande telefonnummer: " + contact.getPhoneNumber());
                IO.print("Ändra/Byt telefonnummer till: ");
                String updatedPhoneNumber = input.nextLine();
                contact.setPhoneNumber(updatedPhoneNumber);
                IO.println("Telefonnummer har nu ändrats!");
            }
            default -> {
                IO.println("Nuvarande okänt fält: " + "-");
            }
        }
        saveContacts();
        IO.println("");
    }

    void loadContacts() {
        if (!Files.exists(file)) {
            return;
        }

        try {
            String fileTextContent = Files.readString(file);
            Contact[] array = gson.fromJson(fileTextContent, Contact[].class);

            for (Contact contact : array) {
                contacts.add(contact);
            }
        } catch (IOException e) {
            IO.println("Lyckades inte läsa in JSON filen");
        }
    }

    void saveContacts() {
        try {
            Files.writeString(file, gson.toJson(contacts));
        } catch (IOException e) {
            IO.println("Lyckades inte spara kontakten eller ändringen av kontakten");
        }
    }
}
