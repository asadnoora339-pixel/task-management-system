/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author asm
 */
package lab.prog;


import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileUtil {

    public static ArrayList<Task> loadTasksFromCSV(String fileName) {
        ArrayList<Task> tasks = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 5) {
                    int id = Integer.parseInt(data[0].trim());
                    String title = data[1].trim();
                    String status = data[2].trim();
                    String addedBy = data[3].trim();
                    LocalDate date = LocalDate.parse(data[4].trim());

                    tasks.add(new Task(id, title, status, addedBy, date));
                }
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("File loading failed.");
        }

        return tasks;
    }
}
