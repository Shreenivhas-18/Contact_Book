import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContactBook {
    private List<Contact> contacts = new ArrayList<>();
    private static final String FILENAME = "contacts.dat";

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i+1) + ". " + contacts.get(i));
        }
    }

    public void searchContact(String name) {
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println("Contact not found.");
    }

    public boolean deleteContact(int index) {
        if (index > 0 && index <= contacts.size()) {
            contacts.remove(index - 1);
            return true;
        }
        return false;
    }

    public void editContact(int index, Contact updated) {
        if (index > 0 && index <= contacts.size()) {
            contacts.set(index - 1, updated);
        }
    }

    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILENAME))) {
            oos.writeObject(contacts);
            System.out.println("Contacts saved to file.");
        } catch (IOException e) {
            System.out.println("Save failed: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        File file = new File(FILENAME);
        if (!file.exists()) {
            System.out.println("No saved contacts found.");
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            contacts = (List<Contact>) ois.readObject();
            System.out.println("Contacts loaded from file.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Load failed: " + e.getMessage());
        }
    }

    public int size() { return contacts.size(); }
}
