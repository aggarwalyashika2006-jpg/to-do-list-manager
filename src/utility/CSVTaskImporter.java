package utility;

import model.Task;
import model.TaskCategory;
import model.TaskPriority;
import model.TaskStatus;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CSVTaskImporter {


    private static final String INPUT_FOLDER = "outputs";

    private static final String FILE_NAME = "tasks_import.csv";



    private CSVTaskImporter() {

    }




    public static List<Task> importTasks() {


        List<Task> tasks = new ArrayList<>();


        File file =
                new File(
                        INPUT_FOLDER
                                + File.separator
                                + FILE_NAME
                );



        if(!file.exists()) {


            System.out.println(
                    "Import file not found."
            );


            return tasks;

        }



        try(
                BufferedReader reader =
                        new BufferedReader(
                                new FileReader(file)
                        )
        ) {



            // Skip CSV header

            reader.readLine();



            String line;



            while(
                    (line = reader.readLine())
                            != null
            ) {



                String[] data =
                        line.split(",");



                if(data.length < 8) {

                    continue;

                }



                int id =
                        Integer.parseInt(data[0]);



                String title =
                        data[1];



                String description =
                        data[2];



                String notes =
                        data[3];



                TaskPriority priority =
                        TaskPriority.valueOf(
                                data[4]
                        );



                TaskCategory category =
                        TaskCategory.valueOf(
                                data[5]
                        );



                TaskStatus status =
                        TaskStatus.valueOf(
                                data[6]
                        );



                LocalDate dueDate =
                        LocalDate.parse(
                                data[7]
                        );



                Task task =
                        new Task(
                                id,
                                title,
                                description,
                                notes,
                                priority,
                                category,
                                status,
                                dueDate
                        );



                tasks.add(task);


            }



            LoggerUtility.log(
                    "Tasks imported from CSV"
            );



            System.out.println(
                    "Tasks imported successfully."
            );



        }

        catch(Exception e) {



            System.out.println(
                    "CSV Import Failed."
            );



            LoggerUtility.log(
                    "CSV Import Error: "
                            + e.getMessage()
            );


        }



        return tasks;

    }


}