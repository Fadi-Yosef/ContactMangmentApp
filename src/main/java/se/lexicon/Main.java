package se.lexicon;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ContactDAO dao = new ContactDAO();

        int choice;

        do {

            System.out.println("\n=== Contact Management ===");
            System.out.println("1. Add Contact");
            System.out.println("2. Search by Name");
            System.out.println("3. Display All Contacts");
            System.out.println("4. Search by Mobile");
            System.out.println("5. Delete Contact");
            System.out.println("6. Update Contact");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter mobile: ");
                    String mobile = scanner.nextLine();

                    if (dao.addContact(name, mobile))
                        System.out.println("Contact added!");
                    else
                        System.out.println("Duplicate contact!");

                    break;

                case 2:

                    System.out.print("Enter name: ");
                    dao.searchByName(scanner.nextLine());

                    break;

                case 3:

                    dao.displayAll();
                    break;

                case 4:

                    System.out.print("Enter mobile: ");
                    dao.searchByMobile(scanner.nextLine());

                    break;

                case 5:

                    System.out.print("Enter name to delete: ");

                    if (dao.deleteContact(scanner.nextLine()))
                        System.out.println("Contact deleted.");
                    else
                        System.out.println("Contact not found.");

                    break;

                case 6:

                    System.out.print("Enter name to update: ");
                    String updateName = scanner.nextLine();

                    System.out.print("Enter new mobile: ");
                    String newMobile = scanner.nextLine();

                    if (dao.updateContact(updateName, newMobile))
                        System.out.println("Contact updated.");
                    else
                        System.out.println("Contact not found.");

                    break;
                case 7:
                    dao.exportToCSV();
                    break;
                case 0:
                    System.out.println("Goodbye.");
                    break;

                default:
                    System.out.println("Invalid option.");

            }

        } while (choice != 0);

        scanner.close();
    }
}