package util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class FileManager {

    public static void saveToFile(String data) {

        File file = new File("library_report.txt");

        try (FileWriter writer = new FileWriter(file)) {

            writer.write(data);

            System.out.println("Data saved successfully!");
            System.out.println("File Location: " + file.getAbsolutePath());

        } catch (IOException e) {

            System.out.println("File saving failed!");
            System.out.println(e.getMessage());

        }
    }
}