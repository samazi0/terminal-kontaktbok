import java.util.ArrayList;
import java.util.Scanner;
import models.Contact;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

public class Main {
    private final Scanner input = new Scanner(System.in);
    private final ArrayList<Contact> contacts = new ArrayList<>();

    // Related to loading and saving to JSON file
    private final Path file = Path.of("contacts.json");
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    void main() {
        loadContacts();

        while (true) {
            printMainMenu();
            int menuChoice = readInt("Val: ");

            switch (menuChoice) {
                case 1 -> createContact();
                case 2 -> showContacts();
                case 0 -> { return; }
                default -> readLine("OKÄNT MENYVAL: Tryck ENTER för att försöka igen...");
            }
        }
    }

    void printMainMenu() {
        IO.print("\033[H\033[2J");
        IO.println("=== Kontaktbok ===");
        IO.println("1. Skapa en ny kontakt");
        IO.println("2. Visa alla kontakter");
        IO.println("0. Avsluta");
    }

    void createContact() {
        IO.print("\033[H\033[2J");
        IO.println("=== Skapa en ny kontakt ===");

        String name = readName("Namn: ");
        String email = readEmail("E-post: ");
        String phoneNumber = readPhoneNumber("Telefonnummer: ");

        Contact contact = new Contact(name, email, phoneNumber);
        contacts.add(contact);
        saveContacts();

        IO.print("\033[H\033[2J");
        IO.println("Ny kontakt skapad!");
        IO.println("Namn: " + contact.getName() + " | E-post: " + contact.getEmail() + " | Telefonnummer: " + contact.getPhoneNumber());
        IO.println();
        readLine("Tryck ENTER för att fortsätta...");
    }

    void showContacts() {
        while (true) {
            IO.print("\033[H\033[2J");
            IO.println("=== Alla dina kontakter ===");

            if (contacts.isEmpty()) {
                IO.println("Du har inga kontakter.");
                readLine("Tryck ENTER för att fortsätta...");
                return;
            }

            for (int i = 0; i < contacts.size(); i++) {
                Contact contact = contacts.get(i);
                IO.println((i + 1) + ". " + contact.getName());
            }

            IO.println("0. Gå tillbaka till huvudmeny");
            int choice = readContact("Val: ");
            if (choice == 0) {
                return;
            }
            int index = choice - 1;
            Contact contact = contacts.get(index);
            showContactDetails(contact);
        }
    }

    void showContactDetails(Contact contact) {
        while (true) {
            IO.print("\033[H\033[2J");
            IO.println(contact.getName() + " | " + contact.getEmail() + " | " + contact.getPhoneNumber());
            IO.println();

            IO.println("1. Ändra namn");
            IO.println("2. Ändra e-post");
            IO.println("3. Ändra telefonnummer");
            IO.println("4. Ta bort kontakt");
            IO.println("0. Gå tillbaka till alla kontakter");
            int menuChoice = readInt("Val: ");

            switch (menuChoice) {
                case 1 -> editContact(contact, "name");
                case 2 -> editContact(contact, "email");
                case 3 -> editContact(contact, "phoneNumber");
                case 4 -> {
                    removeContact(contact);
                    if (!contacts.contains(contact)) {
                        return;
                    }
                }
                case 0 -> { return; }
                default -> readLine("OKÄNT MENYVAL: Tryck ENTER för att försöka igen...");
            }
        }
    }

    void removeContact(Contact contact) {
        IO.print("\033[H\033[2J");
        IO.println(contact.getName() + " | " + contact.getEmail() + " | " + contact.getPhoneNumber());

        boolean answer = readYesNo("Är du säker på att du vill ta bort den här kontakten? (ja/nej): ");

        if (answer) {
            // Remove the contact
            contacts.remove(contact);
            saveContacts();
            IO.println();
            IO.println("Kontakten är nu borttagen!");
            readLine("Tryck ENTER för att fortsätta...");
        } else {
            // Cancel removing of contact
            IO.println("Du har valt att inte ta bort kontakten.");
            readLine("Tryck ENTER för att fortsätta...");
        }
        return;
    }

    void editContact(Contact contact, String editType) {
        IO.print("\033[H\033[2J");

        switch (editType) {
            case "name" -> {
                IO.println("Nuvarande namn: " + contact.getName());
                String updatedName = readName("Ändra namn till: ");
                contact.setName(updatedName);
                IO.println("Namn har nu ändrats!");
            }
            case "email" -> {
                IO.println("Nuvarande e-post: " + contact.getEmail());
                String updatedEmail = readEmail("Ändra e-post till: ");
                contact.setEmail(updatedEmail);
                IO.println("E-post har nu ändrats!");
            }
            case "phoneNumber" -> {
                IO.println("Nuvarande telefonnummer: " + contact.getPhoneNumber());
                String updatedPhoneNumber = readPhoneNumber("Ändra telefonnummer till: ");
                contact.setPhoneNumber(updatedPhoneNumber);
                IO.println("Telefonnummer har nu ändrats!");
            }
            default -> {
                IO.println("Nuvarande okänt fält: " + "-");
            }
        }
        saveContacts();
        IO.println();
        readLine("Tryck ENTER för att fortsätta...");
    }

    void loadContacts() {
        if (!Files.exists(file)) {
            return;
        }

        try {
            String fileTextContent = Files.readString(file);
            Contact[] array = gson.fromJson(fileTextContent, Contact[].class);

            if (array == null) {
                return;
            }

            int skipped = 0;
            for (Contact contact : array) {
                if (contact.isValid()) {
                    contacts.add(contact);
                } else {
                    skipped++;
                }
            }

            IO.println("Läste in " + contacts.size() + " kontakter.");
            if (skipped > 0) {
                IO.println("Hoppade över " + skipped + " kontakter med ogiltiga värden.");
            }
        } catch (IOException e) {
            IO.println("Lyckades inte läsa in JSON filen");
        } catch (JsonSyntaxException e) {
            IO.println("Filen följer inte JSON syntax och lästes inte in");
        }
    }

    void saveContacts() {
        try {
            Files.writeString(file, gson.toJson(contacts));
        } catch (IOException e) {
            IO.println("Lyckades inte spara kontakten eller ändringen av kontakten");
        }
    }

    String readLine(String message) {
        IO.print(message);
        return input.nextLine().strip();
    }

    int readInt(String message) {
        while (true) {
            String number = readLine(message);

            try {
                return Integer.parseInt(number);
            } catch (NumberFormatException e) {
                IO.println("Skriv ett heltal.");
            }
        }
    }

    boolean readYesNo(String message) {
        while (true) {
            String answer = readLine(message);

            if (answer.equalsIgnoreCase("ja")) {
                return true;
            } else if (answer.equalsIgnoreCase("nej")) {
                return false;
            } else {
                IO.println("Svara ja eller nej.");
            }
        }
    }

    String readName(String message) {
        while (true) {
            String name = readLine(message);
            if (Contact.isValidName(name)) {
                return name;
            }
            IO.println("Namn får inte vara tomt.");
        }
    }

    String readEmail(String message) {
        while (true) {
            String email = readLine(message);
            if (!Contact.isValidEmail(email)) {
                IO.println("E-post måste innehålla @");
            } else if (findContactByEmail(email) != null) {
                IO.println("Det finns redan en kontakt med denna e-postadress.");
            } else {
                return email;
            }
        }
    }

    String readPhoneNumber(String message) {
        while (true) {
            String phoneNumber = readLine(message);
            if (Contact.isValidPhoneNumber(phoneNumber)) {
                return phoneNumber;
            }
            IO.println("Skriv ett giltigt telefonnummer.");
        }
    }

    int readContact(String message) {
        while (true) {
            int contactNumber = readInt(message);

            if (contactNumber == 0) {
                return contactNumber;
            }

            try {
                int index = contactNumber - 1;
                Contact contact = contacts.get(index);
                return contactNumber;
            } catch (IndexOutOfBoundsException e) {
                IO.println("Oglitigt val!");
            }
        }
    }

    Contact findContactByEmail(String email) {
        for (Contact contact : contacts) {
            if (contact.getEmail().equalsIgnoreCase(email)) {
                return contact;
            }
        }
        return null;
    }
}
