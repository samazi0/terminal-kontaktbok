package models;

public class Contact {
    private String name;
    private String email;
    private String phoneNumber;

    public Contact(String name, String email, String phoneNumber) {
        if (!isValidName(name)) {
            throw new IllegalArgumentException("Oglitigt namn.");
        }

        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Oglitig e-postadress.");
        }

        if (!isValidPhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Oglitigt telefonnummer.");
        }

        this.name = name.strip();
        this.email = email.strip();
        this.phoneNumber = phoneNumber.strip();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setName(String name) {
        if (isValidName(name)) {
            this.name = name;
        }
    }

    public void setEmail(String email) {
        if (isValidEmail(email)) {
            this.email = email;
        }
    }

    public void setPhoneNumber(String phoneNumber) {
        if (isValidPhoneNumber(phoneNumber)) {
            this.phoneNumber = phoneNumber;
        }
    }

    public static boolean isValidName(String name) {
        if (name == null || name.strip().isEmpty()) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean isValidEmail(String email) {
        if (email == null || !email.contains("@")) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean isValidPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.strip().isEmpty()) {
            return false;
        } else {
            return true;
        }
    }

    public boolean isValid() {
        if (isValidName(name) && isValidEmail(email) && isValidPhoneNumber(phoneNumber)) {
            return true;
        }
        return false;
    }
}
