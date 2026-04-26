package lab.prog;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.ArrayList;

public class Main extends Application {

    private ArrayList<Task> tasks;
    private ListView<Task> listView;
    private Label totalLabel;

    private TextField titleField;
    private TextField statusField;
    private TextField addedByField;
    private TextField dateField;

    private int nextId = 1;
    private VBox root;

    @Override
    public void start(Stage stage) {

        tasks = FileUtil.loadTasksFromCSV("tasks.csv");

        for (Task task : tasks) {
            if (task.getId() >= nextId) {
                nextId = task.getId() + 1;
            }
        }

        MenuBar menuBar = createMenuBar();

        Label appTitle = new Label("Task Management System");
        appTitle.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subTitle = new Label("Add, view, filter, and analyze your tasks easily");
        subTitle.setStyle("-fx-font-size: 15px; -fx-text-fill: #ecf0f1;");

        VBox header = new VBox(6, appTitle, subTitle);
        header.setStyle(
                "-fx-padding: 25;" +
                "-fx-background-color: linear-gradient(to right, #1e3c72, #2a5298);" +
                "-fx-background-radius: 0 0 20 20;"
        );

        listView = new ListView<>();
        listView.setItems(FXCollections.observableArrayList(tasks));
        listView.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 15;" +
                "-fx-border-radius: 15;" +
                "-fx-border-color: #dcdde1;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 12, 0, 0, 4);"
        );

        totalLabel = new Label("Total Tasks: " + tasks.size());
        totalLabel.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #2c3e50;" +
                "-fx-padding: 10;" +
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;"
        );

        titleField = new TextField();
        titleField.setPromptText("Task Title");

        statusField = new TextField();
        statusField.setPromptText("open / closed");

        addedByField = new TextField();
        addedByField.setPromptText("Added By");

        dateField = new TextField();
        dateField.setPromptText("yyyy-mm-dd");

        Button addButton = new Button("Add Task");
        addButton.setOnAction(e -> addTask());

        HBox formBox = new HBox(12, titleField, statusField, addedByField, dateField, addButton);
        formBox.setStyle(
                "-fx-padding: 18;" +
                "-fx-background-color: white;" +
                "-fx-background-radius: 16;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 12, 0, 0, 4);"
        );

        Button aliButton = new Button("Tasks Added By Ali");
        aliButton.setOnAction(e -> showTasks(TaskController.getTasksByUser(tasks, "Ali")));

        Button earliestButton = new Button("Earliest 4 Tasks");
        earliestButton.setOnAction(e -> showTasks(TaskController.getEarliestFourTasks(tasks)));

        Button sevenLettersButton = new Button("Start with A and 7 Letters");
        sevenLettersButton.setOnAction(e -> showTasks(TaskController.getTasksStartWithAAndSevenLetters(tasks)));

        Button mostActiveButton = new Button("Most Active User");
        mostActiveButton.setOnAction(e -> showMessage("Most Active User",
                TaskController.getMostActiveUser(tasks)));

        Button countStatusButton = new Button("Count Open / Closed");
        countStatusButton.setOnAction(e -> showMessage("Task Status Count",
                "Open Tasks: " + TaskController.countOpenTasks(tasks)
                        + "\nClosed Tasks: " + TaskController.countClosedTasks(tasks)));

        Button samiButton = new Button("Count Sami Tasks");
        samiButton.setOnAction(e -> showMessage("Sami Tasks",
                "Tasks Added By Sami: " + TaskController.countTasksByUser(tasks, "Sami")));

        Button showAllButton = new Button("Show All Tasks");
        showAllButton.setOnAction(e -> refreshList());

        HBox buttonsBox = new HBox(10,
                aliButton,
                earliestButton,
                sevenLettersButton,
                mostActiveButton,
                countStatusButton,
                samiButton,
                showAllButton
        );

        buttonsBox.setStyle(
                "-fx-padding: 15;" +
                "-fx-background-color: white;" +
                "-fx-background-radius: 16;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.10), 10, 0, 0, 3);"
        );

        for (javafx.scene.Node n : buttonsBox.getChildren()) {
            if (n instanceof Button) {
                Button b = (Button) n;
                b.setStyle(
                        "-fx-background-color: #3498db;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 8 14;"
                );
            }
        }

        addButton.setStyle(
                "-fx-background-color: #27ae60;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 8 18;"
        );

        root = new VBox(18, menuBar, header, formBox, buttonsBox, listView, totalLabel);
        root.setStyle(
                "-fx-padding: 0 25 25 25;" +
                "-fx-background-color: #eef3f7;" +
                "-fx-font-family: 'Segoe UI';" +
                "-fx-font-size: 14px;"
        );

        Scene scene = new Scene(root, 1200, 700);

        stage.setTitle("Task Management System");
        stage.setScene(scene);
        stage.show();
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> System.exit(0));
        fileMenu.getItems().add(exitItem);

        Menu appearanceMenu = new Menu("Appearance");

        MenuItem fontArial = new MenuItem("Arial Font");
        fontArial.setOnAction(e -> root.setStyle(
                "-fx-padding: 0 25 25 25;" +
                "-fx-background-color: #eef3f7;" +
                "-fx-font-family: Arial;" +
                "-fx-font-size: 14px;"
        ));

        MenuItem fontVerdana = new MenuItem("Verdana Font");
        fontVerdana.setOnAction(e -> root.setStyle(
                "-fx-padding: 0 25 25 25;" +
                "-fx-background-color: #eef3f7;" +
                "-fx-font-family: Verdana;" +
                "-fx-font-size: 15px;"
        ));

        MenuItem boldStyle = new MenuItem("Bold Style");
        boldStyle.setOnAction(e -> root.setStyle(
                "-fx-padding: 0 25 25 25;" +
                "-fx-background-color: #eef3f7;" +
                "-fx-font-family: 'Segoe UI';" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        ));

        appearanceMenu.getItems().addAll(fontArial, fontVerdana, boldStyle);

        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> showMessage("About",
                "Task Management System\nJavaFX Application\nProgramming III Lab"));
        helpMenu.getItems().add(aboutItem);

        menuBar.getMenus().addAll(fileMenu, appearanceMenu, helpMenu);

        return menuBar;
    }

    private void addTask() {
        try {
            String title = titleField.getText().trim();
            String status = statusField.getText().trim();
            String addedBy = addedByField.getText().trim();
            String dateText = dateField.getText().trim();

            if (title.isEmpty() || status.isEmpty() || addedBy.isEmpty() || dateText.isEmpty()) {
                showError("All fields are required.");
                return;
            }

            if (!status.equalsIgnoreCase("open") && !status.equalsIgnoreCase("closed")) {
                showError("Status must be open or closed.");
                return;
            }

            LocalDate date = LocalDate.parse(dateText);

            Task newTask = new Task(nextId, title, status, addedBy, date);
            tasks.add(newTask);
            nextId++;

            refreshList();
            clearFields();

        } catch (Exception e) {
            showError("Invalid date format. Use yyyy-mm-dd.");
        }
    }

    private void refreshList() {
        listView.setItems(FXCollections.observableArrayList(tasks));
        totalLabel.setText("Total Tasks: " + tasks.size());
    }

    private void showTasks(ArrayList<Task> selectedTasks) {
        listView.setItems(FXCollections.observableArrayList(selectedTasks));
        totalLabel.setText("Displayed Tasks: " + selectedTasks.size());
    }

    private void clearFields() {
        titleField.clear();
        statusField.clear();
        addedByField.clear();
        dateField.clear();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Input");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}