package util;

import java.util.ArrayList;
import java.util.HashMap;

public class LibraryCollection {

    public static void main(String[] args) {

        ArrayList<String> bookNames = new ArrayList<>();

        bookNames.add("Madol Doova");
        bookNames.add("Gamperaliya");
        bookNames.add("Viragaya");

        System.out.println("Book List:");

        for (String book : bookNames) {
            System.out.println(book);
        }

        HashMap<Integer, String> members = new HashMap<>();

        members.put(1, "Kavindi");
        members.put(2, "Tharushi");
        members.put(3, "Nimal");

        System.out.println("Member List:");

        for (Integer id : members.keySet()) {
            System.out.println(id + " - " + members.get(id));
        }

        System.out.println("--------------------");

        try {

            BookValidator.validateBookName("Madol Doova");

            BookValidator.validateBookName("A");
        } catch (InvalidInputException e) {

            System.out.println("Error: " + e.getMessage());

        }

        System.out.println("--------------------");

        FileManager.saveToFile(
                "Library Management System Report\n"
                + "Total Books: 3\n"
                + "Total Members: 3"
        );

    }
}