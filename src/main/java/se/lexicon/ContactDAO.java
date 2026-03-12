package se.lexicon;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ContactDAO {

    private Map<String, String> contacts = new HashMap<>();

    // Add contact
    public boolean addContact(String name, String mobile) {

        // Validate mobile number
        if (!mobile.matches("07\\d{8}")) {
            return false;
        }

        // Check duplicate name
        if (contacts.containsKey(name)) {
            return false;
        }

        contacts.put(name, mobile);
        return true;
    }

    // Search by name
    public void searchByName(String name) {
        if (contacts.containsKey(name)) {
            System.out.println(name + " : " + contacts.get(name));
        } else {
            System.out.println("Contact not found.");
        }
    }

    // Search by mobile
    public void searchByMobile(String mobile) {
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            if (entry.getValue().equals(mobile)) {
                System.out.println(entry.getKey() + " : " + mobile);
                return;
            }
        }
        System.out.println("Mobile not found.");
    }

    // Display all contacts
    public void displayAll() {
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // Delete contact
    public boolean deleteContact(String name) {
        if (contacts.containsKey(name)) {
            contacts.remove(name);
            return true;
        }
        return false;
    }

    // Update contact
    public boolean updateContact(String name, String newMobile) {
        if (contacts.containsKey(name)) {
            contacts.put(name, newMobile);
            return true;
        }
        return false;
    }

    // Export contacts to CSV
    public void exportToCSV() {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter("contacts.csv"))) {

            writer.write("Name,Mobile");
            writer.newLine();

            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue());
                writer.newLine();
            }

            System.out.println("Contacts exported to contacts.csv");

        } catch (IOException e) {
            System.out.println("Export failed.");
        }
    }
}