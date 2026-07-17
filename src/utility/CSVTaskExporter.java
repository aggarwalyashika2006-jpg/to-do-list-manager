package utility;

import model.Task;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVTaskExporter {


    private static final String EXPORT_FOLDER = "outputs";

    private static final String FILE_NAME = "tasks_export.csv";



    private CSVTaskExporter() {

    }




    public static void exportTasks(List<Task> taskList) {


        try {


            File folder =
                    new File(EXPORT_FOLDER);


            if(!folder.exists()) {

                folder.mkdirs();

            }



            File file =
                    new File(
                            EXPORT_FOLDER
                                    + File.separator
                                    + FILE_NAME
                    );



            FileWriter writer =
                    new FileWriter(file);



            // CSV Header

            writer.append(
                    "Task ID,Title,Description,Notes,Priority,Category,Status,Due Date,Created Date,Completed Date\n"
            );



            for(Task task : taskList) {


                writer.append(
                        String.valueOf(task.getTaskId())
                );


                writer.append(",");


                writer.append(
                        clean(task.getTitle())
                );


                writer.append(",");


                writer.append(
                        clean(task.getDescription())
                );


                writer.append(",");


                writer.append(
                        clean(task.getNotes())
                );


                writer.append(",");


                writer.append(
                        String.valueOf(task.getPriority())
                );


                writer.append(",");


                writer.append(
                        String.valueOf(task.getCategory())
                );


                writer.append(",");


                writer.append(
                        String.valueOf(task.getStatus())
                );


                writer.append(",");


                writer.append(
                        String.valueOf(task.getDueDate())
                );


                writer.append(",");


                writer.append(
                        String.valueOf(task.getCreatedDate())
                );


                writer.append(",");


                writer.append(
                        String.valueOf(task.getCompletedDate())
                );


                writer.append("\n");


            }



            writer.flush();

            writer.close();



            LoggerUtility.log(
                    "Tasks exported to CSV"
            );



            System.out.println(
                    "Tasks exported successfully."
            );


        }

        catch(IOException e) {


            System.out.println(
                    "CSV Export Failed."
            );


            LoggerUtility.log(
                    "CSV Export Failed: "
                            + e.getMessage()
            );


        }


    }




    private static String clean(String value) {


        if(value == null) {

            return "";

        }


        return value.replace(
                ",",
                " "
        );


    }


}