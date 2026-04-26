/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author asm
 */
package lab.prog;


import java.util.*;
import java.util.stream.Collectors;

public class TaskController {

    public static ArrayList<Task> getTasksByUser(ArrayList<Task> tasks, String user) {
        return tasks.stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase(user))
                .sorted(Comparator.comparing(Task::getId))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public static ArrayList<Task> getEarliestFourTasks(ArrayList<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getCreationDate))
                .limit(4)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public static ArrayList<Task> getTasksStartWithAAndSevenLetters(ArrayList<Task> tasks) {
        return tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().startsWith("a"))
                .filter(t -> t.getTitle().length() == 7)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public static String getMostActiveUser(ArrayList<Task> tasks) {
        if (tasks.isEmpty()) {
            return "No tasks available";
        }

        return tasks.stream()
                .collect(Collectors.groupingBy(Task::getAddedBy, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }

    public static long countOpenTasks(ArrayList<Task> tasks) {
        return tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("open"))
                .count();
    }

    public static long countClosedTasks(ArrayList<Task> tasks) {
        return tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("closed"))
                .count();
    }

    public static long countTasksByUser(ArrayList<Task> tasks, String user) {
        return tasks.stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase(user))
                .count();
    }
}