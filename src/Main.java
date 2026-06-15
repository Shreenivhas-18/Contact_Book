import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactBook book = new ContactBook();
        book.loadFromFile();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Contact Book ===");
            System.out.println("1. Add Contact");
            System.out.println("2. View All");
            System.out.println("3. Search by Name");
            System.out.println("4. Delete");
            System.out.println("5. Edit");
            System.out.println("6. Save");
            System.out.println("7. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    book.addContact(new Contact(name, phone, email));
                    System.out.println("Added!");
                    break;
                case 2:
                    book.viewContacts();
                    break;
                case 3:
                    System.out.print("Search name: ");
                    book.searchContact(sc.nextLine());
                    break;
                case 4:
                    book.viewContacts();
                    System.out.print("Delete number: ");
                    if (book.deleteContact(sc.nextInt())) {
                        System.out.println("Deleted!");
                    } else {
                        System.out.println("Invalid index.");
                    }
                    sc.nextLine();
                    break;
                case 5:
                    book.viewContacts();
                    System.out.print("Edit number: ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New name: ");
                    name = sc.nextLine();
                    System.out.print("New phone: ");
                    phone = sc.nextLine();
                    System.out.print("New email: ");
                    email = sc.nextLine();
                    book.editContact(idx, new Contact(name, phone, email));
                    System.out.println("Edited!");
                    break;
                case 6:
                    book.saveToFile();
                    break;
                case 7:
                    book.saveToFile();
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);
        sc.close();
    }
}
