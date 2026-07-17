package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task implements Serializable {

    private static final long serialVersionUID = 2L;

    private int taskId;

    private String title;
    private String description;
    private String notes;

    private TaskPriority priority;
    private TaskCategory category;
    private TaskStatus status;

    private LocalDate dueDate;

    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private LocalDateTime completedDate;

    private boolean recurring;

    public Task(
            int taskId,
            String title,
            String description,
            String notes,
            TaskPriority priority,
            TaskCategory category,
            TaskStatus status,
            LocalDate dueDate
    ) {

        this.taskId = taskId;

        this.title = title;
        this.description = description;
        this.notes = notes;

        this.priority = priority;
        this.category = category;
        this.status = status;

        this.dueDate = dueDate;

        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();

        this.completedDate = null;

        this.recurring = false;

    }


    // ==========================
    // Getters
    // ==========================


    public int getTaskId() {

        return taskId;

    }


    public String getTitle() {

        return title;

    }


    public String getDescription() {

        return description;

    }


    public String getNotes() {

        return notes;

    }


    public TaskPriority getPriority() {

        return priority;

    }


    public TaskCategory getCategory() {

        return category;

    }


    public TaskStatus getStatus() {

        return status;

    }


    public LocalDate getDueDate() {

        return dueDate;

    }


    public LocalDateTime getCreatedDate() {

        return createdDate;

    }


    public LocalDateTime getUpdatedDate() {

        return updatedDate;

    }


    public LocalDateTime getCompletedDate() {

        return completedDate;

    }


    public boolean isRecurring() {

        return recurring;

    }



    // ==========================
    // Setters
    // ==========================


    public void setTitle(String title) {

        this.title = title;

        updateModifiedTime();

    }


    public void setDescription(String description) {

        this.description = description;

        updateModifiedTime();

    }


    public void setNotes(String notes) {

        this.notes = notes;

        updateModifiedTime();

    }


    public void setPriority(TaskPriority priority) {

        this.priority = priority;

        updateModifiedTime();

    }


    public void setCategory(TaskCategory category) {

        this.category = category;

        updateModifiedTime();

    }


    public void setStatus(TaskStatus status) {

        this.status = status;

        updateModifiedTime();

    }


    public void setDueDate(LocalDate dueDate) {

        this.dueDate = dueDate;

        updateModifiedTime();

    }


    public void setRecurring(boolean recurring) {

        this.recurring = recurring;

        updateModifiedTime();

    }



    // ==========================
    // Task Actions
    // ==========================


    public void markCompleted() {

        this.status = TaskStatus.COMPLETED;

        this.completedDate = LocalDateTime.now();

        updateModifiedTime();

    }


    public void markPending() {

        this.status = TaskStatus.PENDING;

        this.completedDate = null;

        updateModifiedTime();

    }


    public boolean isCompleted() {

        return status == TaskStatus.COMPLETED;

    }


    public boolean isOverdue() {

        return !isCompleted()
                && dueDate.isBefore(LocalDate.now());

    }



    private void updateModifiedTime() {

        this.updatedDate = LocalDateTime.now();

    }



    // ==========================
    // Display
    // ==========================


    @Override
    public String toString() {

        return "\n========================================"
                + "\nTask ID       : " + taskId
                + "\nTitle         : " + title
                + "\nDescription   : " + description
                + "\nNotes         : " + notes
                + "\nPriority      : " + priority
                + "\nCategory      : " + category
                + "\nStatus        : " + status
                + "\nDue Date      : " + dueDate
                + "\nCreated       : " + createdDate
                + "\nUpdated       : " + updatedDate
                + "\nCompleted     : " + completedDate
                + "\nRecurring     : " + recurring
                + "\nOverdue       : " + isOverdue()
                + "\n========================================";

    }

}