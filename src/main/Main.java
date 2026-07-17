package main;

import model.*;
import repository.FileTaskRepository;
import service.TaskService;
import utility.InputValidator;
import utility.LoggerUtility;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import utility.CSVTaskExporter;
import utility.CSVTaskImporter;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final TaskService taskService =
            new TaskService();

    private static final FileTaskRepository repository =
            new FileTaskRepository();


    public static void main(String[] args) {
        LoggerUtility.log("Application Started");
        List<Task> savedTasks = repository.loadTasks();

        taskService.setTaskList(savedTasks);


        System.out.println("\n=================================");
        System.out.println("   TO-DO LIST MANAGER STARTED");
        System.out.println("=================================");


        boolean exit = false;


        while (!exit) {


            showMenu();


            int choice =
                    InputValidator.readInt(
                            scanner,
                            "Enter Choice: "
                    );


            switch(choice) {


                case 1:
                    addTask();
                    break;


                case 2:
                    taskService.viewAllTasks();
                    break;


                case 3:
                    updateTask();
                    break;


                case 4:
                    deleteTask();
                    break;


                case 5:
                    completeTask();
                    break;


                case 6:
                    pendingTask();
                    break;


                case 7:
                    searchTask();
                    break;


                case 8:
                    filterMenu();
                    break;


                case 9:
                    sortMenu();
                    break;


                case 10:
                    taskService.displaySummary();
                    break;


                case 11:
                    CSVTaskExporter.exportTasks(
                        taskService.getTaskList()
                    );
                    break;
                case 12:
                        List<Task> importedTasks =
            CSVTaskImporter.importTasks();
                        taskService.setTaskList(
                                importedTasks
                        );
                        repository.saveTasks(
                                taskService.getTaskList()
                        );
                        break;
                case 13:
                        saveAndExit();
                        exit = true;
                        break;
                default:

                    System.out.println(
                            "Invalid option."
                    );

            }


        }


        scanner.close();


    }



    private static void showMenu() {


        System.out.println("\n=================================");
        System.out.println("        TASK MANAGER MENU");
        System.out.println("=================================");

        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Mark Completed");
        System.out.println("6. Mark Pending");
        System.out.println("7. Search Task");
        System.out.println("8. Filter Tasks");
        System.out.println("9. Sort Tasks");
        System.out.println("10. Dashboard Summary");
        System.out.println("11. Export Tasks To CSV");
        System.out.println("12. Import Tasks From CSV");
        System.out.println("13. Save & Exit");

        System.out.println("=================================");


    }



    private static void addTask() {


        System.out.println("\n========== ADD TASK ==========");


        int id =
                taskService.generateTaskId();



        String title =
                InputValidator.readNonEmptyString(
                        scanner,
                        "Enter Title: "
                );



        System.out.print(
                "Enter Description: "
        );

        String description =
                scanner.nextLine();



        System.out.print(
                "Enter Notes: "
        );

        String notes =
                scanner.nextLine();



        System.out.println(
                "\nSelect Priority"
        );


        int priorityChoice =
                InputValidator.readPriorityChoice(
                        scanner
                );


        TaskPriority priority;


        switch(priorityChoice) {

            case 1:
                priority = TaskPriority.LOW;
                break;

            case 2:
                priority = TaskPriority.MEDIUM;
                break;

            case 3:
                priority = TaskPriority.HIGH;
                break;

            default:
                priority = TaskPriority.CRITICAL;

        }



        System.out.println(
                "\nSelect Category"
        );


        int categoryChoice =
                InputValidator.readCategoryChoice(
                        scanner
                );



        TaskCategory category;



        switch(categoryChoice) {

            case 1:
                category = TaskCategory.PERSONAL;
                break;

            case 2:
                category = TaskCategory.STUDY;
                break;

            case 3:
                category = TaskCategory.WORK;
                break;

            case 4:
                category = TaskCategory.HEALTH;
                break;

            case 5:
                category = TaskCategory.SHOPPING;
                break;

            default:
                category = TaskCategory.OTHER;

        }



        LocalDate dueDate =
                InputValidator.readDueDate(
                        scanner
                );



        Task task =
                new Task(
                        id,
                        title,
                        description,
                        notes,
                        priority,
                        category,
                        TaskStatus.PENDING,
                        dueDate
                );



        taskService.addTask(task);



        repository.saveTasks(
                taskService.getTaskList()
        );



        System.out.println(
                "Task Added Successfully."
        );
        LoggerUtility.log(
            "Task Added: " + task.getTitle()
        );


    }
        private static void updateTask() {

        System.out.println("\n========== UPDATE TASK ==========");

        int id = InputValidator.readInt(
                scanner,
                "Enter Task ID: "
        );


        Task task = taskService.findTaskById(id);


        if (task == null) {

            System.out.println("Task not found.");

            return;

        }


        String title =
                InputValidator.readNonEmptyString(
                        scanner,
                        "Enter New Title: "
                );


        System.out.print("Enter New Description: ");

        String description =
                scanner.nextLine();


        System.out.print("Enter New Notes: ");

        String notes =
                scanner.nextLine();



        System.out.println("\nSelect New Priority");


        int priorityChoice =
                InputValidator.readPriorityChoice(
                        scanner
                );


        TaskPriority priority;


        switch(priorityChoice) {

            case 1:
                priority = TaskPriority.LOW;
                break;

            case 2:
                priority = TaskPriority.MEDIUM;
                break;

            case 3:
                priority = TaskPriority.HIGH;
                break;

            default:
                priority = TaskPriority.CRITICAL;

        }



        System.out.println("\nSelect New Category");


        int categoryChoice =
                InputValidator.readCategoryChoice(
                        scanner
                );


        TaskCategory category;


        switch(categoryChoice) {

            case 1:
                category = TaskCategory.PERSONAL;
                break;

            case 2:
                category = TaskCategory.STUDY;
                break;

            case 3:
                category = TaskCategory.WORK;
                break;

            case 4:
                category = TaskCategory.HEALTH;
                break;

            case 5:
                category = TaskCategory.SHOPPING;
                break;

            default:
                category = TaskCategory.OTHER;

        }



        LocalDate dueDate =
                InputValidator.readDueDate(
                        scanner
                );



        taskService.updateTask(
                id,
                title,
                description,
                notes,
                priority,
                category,
                dueDate
        );


        repository.saveTasks(
                taskService.getTaskList()
        );


        System.out.println(
                "Task Updated Successfully."
        );
        LoggerUtility.log(
            "Task Updated ID: " + id
        );


    }




    private static void deleteTask() {


        System.out.println("\n========== DELETE TASK ==========");


        int id =
                InputValidator.readInt(
                        scanner,
                        "Enter Task ID: "
                );



        boolean deleted =
                taskService.deleteTask(id);



        if (deleted) {


            repository.saveTasks(
                    taskService.getTaskList()
            );


            System.out.println(
                    "Task Deleted Successfully."
            );
            LoggerUtility.log(
                "Task Deleted ID: " + id
            );


        }

        else {


            System.out.println(
                    "Task not found."
            );


        }


    }




    private static void completeTask() {


        System.out.println(
                "\n========== COMPLETE TASK =========="
        );



        int id =
                InputValidator.readInt(
                        scanner,
                        "Enter Task ID: "
                );



        if(taskService.markCompleted(id)) {


            repository.saveTasks(
                    taskService.getTaskList()
            );


            System.out.println(
                    "Task Completed."
            );
            LoggerUtility.log(
                "Task Completed ID: " + id
            );


        }

        else {


            System.out.println(
                    "Task not found."
            );


        }


    }





    private static void pendingTask() {


        System.out.println(
                "\n========== MARK PENDING =========="
        );



        int id =
                InputValidator.readInt(
                        scanner,
                        "Enter Task ID: "
                );



        if(taskService.markPending(id)) {


            repository.saveTasks(
                    taskService.getTaskList()
            );


            System.out.println(
                    "Task marked pending."
            );


        }

        else {


            System.out.println(
                    "Task not found."
            );


        }


    }
        private static void searchTask() {

        System.out.println("\n========== SEARCH TASK ==========");

        System.out.println("1. Search By Title");
        System.out.println("2. Search By Task ID");

        int choice =
                InputValidator.readInt(
                        scanner,
                        "Enter Choice: "
                );


        switch(choice) {


            case 1:

                System.out.print(
                        "Enter Title Keyword: "
                );

                String keyword =
                        scanner.nextLine();


                taskService.printTaskList(
                        taskService.searchByTitle(keyword)
                );

                break;



            case 2:

                int id =
                        InputValidator.readInt(
                                scanner,
                                "Enter Task ID: "
                        );


                taskService.printTaskList(
                        taskService.searchById(id)
                );

                break;



            default:

                System.out.println(
                        "Invalid Choice."
                );

        }


    }





    private static void filterMenu() {


        System.out.println("\n========== FILTER MENU ==========");

        System.out.println("1. Filter By Status");
        System.out.println("2. Filter By Priority");
        System.out.println("3. Filter By Category");
        System.out.println("4. View Overdue Tasks");


        int choice =
                InputValidator.readInt(
                        scanner,
                        "Enter Choice: "
                );



        switch(choice) {



            case 1:

                System.out.println(
                        "\nSelect Status"
                );


                for(TaskStatus status : TaskStatus.values()) {

                    System.out.println(
                            status
                    );

                }


                System.out.print(
                        "Enter Status: "
                );


                try {


                    TaskStatus status =
                            TaskStatus.valueOf(
                                    scanner.nextLine()
                                            .toUpperCase()
                            );


                    taskService.printTaskList(
                            taskService.filterByStatus(status)
                    );


                }

                catch(Exception e) {


                    System.out.println(
                            "Invalid Status."
                    );


                }


                break;




            case 2:


                System.out.println(
                        "\nSelect Priority"
                );


                for(TaskPriority priority : TaskPriority.values()) {

                    System.out.println(
                            priority
                    );

                }


                System.out.print(
                        "Enter Priority: "
                );


                try {


                    TaskPriority priority =
                            TaskPriority.valueOf(
                                    scanner.nextLine()
                                            .toUpperCase()
                            );


                    taskService.printTaskList(
                            taskService.filterByPriority(priority)
                    );


                }

                catch(Exception e) {


                    System.out.println(
                            "Invalid Priority."
                    );


                }


                break;




            case 3:


                System.out.println(
                        "\nSelect Category"
                );


                for(TaskCategory category : TaskCategory.values()) {

                    System.out.println(
                            category
                    );

                }


                System.out.print(
                        "Enter Category: "
                );



                try {


                    TaskCategory category =
                            TaskCategory.valueOf(
                                    scanner.nextLine()
                                            .toUpperCase()
                            );


                    taskService.printTaskList(
                            taskService.filterByCategory(category)
                    );


                }

                catch(Exception e) {


                    System.out.println(
                            "Invalid Category."
                    );


                }


                break;




            case 4:


                taskService.printTaskList(
                        taskService.getOverdueTasks()
                );


                break;




            default:


                System.out.println(
                        "Invalid Choice."
                );


        }


    }





    private static void sortMenu() {


        System.out.println(
                "\n========== SORT MENU =========="
        );


        System.out.println(
                "1. Sort By Due Date"
        );

        System.out.println(
                "2. Sort By Priority"
        );

        System.out.println(
                "3. View Recurring Tasks"
        );



        int choice =
                InputValidator.readInt(
                        scanner,
                        "Enter Choice: "
                );



        switch(choice) {


            case 1:


                taskService.printTaskList(
                        taskService.sortByDueDate()
                );


                break;



            case 2:


                taskService.printTaskList(
                        taskService.sortByPriority()
                );


                break;



            case 3:


                taskService.printTaskList(
                        taskService.getRecurringTasks()
                );


                break;



            default:


                System.out.println(
                        "Invalid Choice."
                );


        }


    }





    private static void saveAndExit() {


        System.out.print(
                "\nSave tasks before exit? (Y/N): "
        );


        String choice =
                scanner.nextLine();



        if(choice.equalsIgnoreCase("Y")) {


            repository.saveTasks(
                    taskService.getTaskList()
            );


            System.out.println(
                    "Tasks saved successfully."
            );


        }


        else {


            System.out.println(
                    "Exiting without saving."
            );


        }
        LoggerUtility.log(
            "Application Closed"
        );
        System.out.println(
            "Thank you for using To-Do List Manager."
        );


    }


}