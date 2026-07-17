# To-Do List Manager - Testing Report


## 1. Add Task Testing

### Test Case:
Create a new task with valid information.

Input:

Title:
Complete Java Project

Description:
Finish OOP based task manager

Priority:
HIGH

Category:
STUDY

Due Date:
2026-08-01


Expected Result:

Task should be created successfully.

Status:
PASS



---

## 2. Empty Title Validation

### Test Case:

Enter empty title.

Input:

Title:
(blank)


Expected Result:

System should reject empty title.

Status:
PASS



---

## 3. Invalid Date Testing

### Test Case:

Enter:

2020-01-01


Expected Result:

System should reject past date.

Status:
PASS



---

## 4. View Task Testing


Expected Result:

All saved tasks should display with:

- ID
- Title
- Description
- Priority
- Category
- Status
- Due Date


Status:
PASS



---

## 5. Update Task Testing


Change:

Title

Description

Priority

Category

Due Date


Expected Result:

Task details should update successfully.


Status:
PASS



---

## 6. Delete Task Testing


Delete existing task.


Expected Result:

Task should disappear from list.


Status:
PASS



---

## 7. Complete Task Testing


Change status:

PENDING → COMPLETED


Expected Result:

Completed date should be stored.


Status:
PASS



---

## 8. In Progress Testing


Change status:

PENDING → IN_PROGRESS


Expected Result:

Task status should update.


Status:
PASS



---

## 9. Search Testing


Search:

"Java"


Expected Result:

All tasks containing Java should appear.


Status:
PASS



---

## 10. Filtering Testing


Filter:

Priority = HIGH


Expected Result:

Only high priority tasks displayed.


Status:
PASS



---

## 11. Sorting Testing


Sort:

By Due Date


Expected Result:

Tasks displayed according to date order.


Status:
PASS



---

## 12. Local Storage Testing


Steps:

1. Add tasks
2. Exit application
3. Restart application


Expected Result:

Previous tasks should automatically load.


Status:
PASS



---

## 13. Missing File Testing


Delete:

data/tasks.dat


Restart application.


Expected Result:

Application should create new storage automatically.


Status:
PASS



---

## 14. CSV Export Testing


Export tasks.


Expected Result:

File created:

outputs/tasks_export.csv


Status:
PASS



---

## 15. CSV Import Testing


Import CSV file.


Expected Result:

Tasks should load successfully.


Status:
PASS