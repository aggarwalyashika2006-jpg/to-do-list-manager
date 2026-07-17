package service;

import exception.InvalidTaskException;
import model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TaskService {

    private final List<Task> taskList;


    public TaskService() {

        taskList = new ArrayList<>();

    }


    public List<Task> getTaskList() {

        return taskList;

    }


    public void setTaskList(List<Task> tasks) {

        taskList.clear();

        if (tasks != null) {

            taskList.addAll(tasks);

        }

    }


    public int generateTaskId() {

        int maxId = 0;

        for (Task task : taskList) {

            maxId = Math.max(
                    maxId,
                    task.getTaskId()
            );

        }

        return maxId + 1;

    }



    public void addTask(Task task) {

        if (task == null) {

            throw new InvalidTaskException(
                    "Task cannot be empty."
            );

        }

        taskList.add(task);

    }



    public void viewAllTasks() {

        printTaskList(taskList);

    }



    public Task findTaskById(int id) {


        return taskList.stream()

                .filter(task ->
                        task.getTaskId() == id)

                .findFirst()

                .orElse(null);

    }



    public boolean updateTask(
            int id,
            String title,
            String description,
            String notes,
            TaskPriority priority,
            TaskCategory category,
            LocalDate dueDate
    ) {


        Task task = findTaskById(id);


        if (task == null) {

            throw new InvalidTaskException(
                    "Task ID does not exist."
            );

        }



        task.setTitle(title);

        task.setDescription(description);

        task.setNotes(notes);

        task.setPriority(priority);

        task.setCategory(category);

        task.setDueDate(dueDate);


        return true;

    }




    public boolean deleteTask(int id) {


        Task task = findTaskById(id);



        if (task == null) {

            throw new InvalidTaskException(
                    "Cannot delete. Task not found."
            );

        }



        taskList.remove(task);


        return true;

    }





    public boolean markCompleted(int id) {


        Task task = findTaskById(id);



        if(task == null) {

            throw new InvalidTaskException(
                    "Task not found."
            );

        }



        task.markCompleted();


        return true;

    }





    public boolean markPending(int id) {


        Task task = findTaskById(id);



        if(task == null) {

            throw new InvalidTaskException(
                    "Task not found."
            );

        }



        task.markPending();


        return true;

    }





    public List<Task> searchByTitle(String keyword) {


        return taskList.stream()

                .filter(task ->
                        task.getTitle()
                                .toLowerCase()
                                .contains(
                                        keyword.toLowerCase()
                                ))

                .collect(Collectors.toList());

    }





    public List<Task> searchById(int id) {


        return taskList.stream()

                .filter(task ->
                        task.getTaskId() == id)

                .collect(Collectors.toList());

    }





    public List<Task> filterByStatus(
            TaskStatus status
    ) {


        return taskList.stream()

                .filter(task ->
                        task.getStatus() == status)

                .collect(Collectors.toList());

    }





    public List<Task> filterByPriority(
            TaskPriority priority
    ) {


        return taskList.stream()

                .filter(task ->
                        task.getPriority() == priority)

                .collect(Collectors.toList());

    }





    public List<Task> filterByCategory(
            TaskCategory category
    ) {


        return taskList.stream()

                .filter(task ->
                        task.getCategory() == category)

                .collect(Collectors.toList());

    }





    public List<Task> sortByDueDate() {


        return taskList.stream()

                .sorted(
                        Comparator.comparing(
                                Task::getDueDate
                        )
                )

                .collect(Collectors.toList());

    }





    public List<Task> sortByPriority() {


        return taskList.stream()

                .sorted(
                        Comparator.comparing(
                                Task::getPriority
                        ).reversed()
                )

                .collect(Collectors.toList());

    }





    public List<Task> getOverdueTasks() {


        return taskList.stream()

                .filter(Task::isOverdue)

                .collect(Collectors.toList());

    }





    public List<Task> getRecurringTasks() {


        return taskList.stream()

                .filter(Task::isRecurring)

                .collect(Collectors.toList());

    }





    public void displaySummary() {


        long total =
                taskList.size();



        long completed =
                taskList.stream()

                        .filter(Task::isCompleted)

                        .count();




        long pending =
                taskList.stream()

                        .filter(task ->
                                task.getStatus()
                                ==
                                TaskStatus.PENDING)

                        .count();




        long overdue =
                getOverdueTasks().size();




        System.out.println(
                "\n========== DASHBOARD =========="
        );


        System.out.println(
                "Total Tasks : " + total
        );

        System.out.println(
                "Completed   : " + completed
        );

        System.out.println(
                "Pending     : " + pending
        );

        System.out.println(
                "Overdue     : " + overdue
        );


        System.out.println(
                "==============================="
        );


    }





    public void printTaskList(
            List<Task> tasks
    ) {


        if(tasks == null || tasks.isEmpty()) {


            System.out.println(
                    "No tasks found."
            );


            return;

        }




        for(Task task : tasks) {


            System.out.println(task);


        }


    }

}