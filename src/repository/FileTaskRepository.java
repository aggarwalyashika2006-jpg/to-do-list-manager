package repository;

import exception.StorageException;
import model.Task;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileTaskRepository {

    private static final String DATA_FOLDER = "data";
    private static final String FILE_NAME = "tasks.dat";
    private static final String BACKUP_FILE_NAME = "tasks_backup.dat";


    private final File taskFile =
            new File(DATA_FOLDER + File.separator + FILE_NAME);


    private final File backupFile =
            new File(DATA_FOLDER + File.separator + BACKUP_FILE_NAME);



    public FileTaskRepository() {

        createDataFolder();

    }



    private void createDataFolder() {

        File folder = new File(DATA_FOLDER);


        if (!folder.exists()) {

            folder.mkdirs();

        }

    }




    // ==============================
    // SAVE TASKS
    // ==============================

    public void saveTasks(List<Task> taskList) {


        try {


            createBackup();


            try(ObjectOutputStream output =
                        new ObjectOutputStream(
                                new FileOutputStream(taskFile)
                        )) {


                output.writeObject(taskList);


            }



        } catch(IOException e) {


            throw new StorageException(
                    "Unable to save task data.",
                    e
            );


        }


    }





    // ==============================
    // LOAD TASKS
    // ==============================

    @SuppressWarnings("unchecked")
    public List<Task> loadTasks() {


        if(!taskFile.exists()) {


            return new ArrayList<>();


        }




        try(ObjectInputStream input =
                    new ObjectInputStream(
                            new FileInputStream(taskFile)
                    )) {



            Object data =
                    input.readObject();



            if(data instanceof List<?>) {


                return (List<Task>) data;


            }



        }

        catch(IOException | ClassNotFoundException e) {



            System.out.println(
                    "Main storage corrupted."
            );


            System.out.println(
                    "Trying backup recovery..."
            );



            return loadBackup();



        }



        return new ArrayList<>();

    }





    // ==============================
    // CREATE BACKUP
    // ==============================

    private void createBackup() {


        if(!taskFile.exists()) {


            return;


        }




        try(
                FileInputStream input =
                        new FileInputStream(taskFile);

                FileOutputStream output =
                        new FileOutputStream(backupFile)
        ) {



            byte[] buffer =
                    new byte[1024];


            int length;



            while((length=input.read(buffer))>0) {


                output.write(
                        buffer,
                        0,
                        length
                );


            }




        }

        catch(IOException ignored) {


        }


    }





    // ==============================
    // LOAD BACKUP
    // ==============================

    @SuppressWarnings("unchecked")
    private List<Task> loadBackup() {


        if(!backupFile.exists()) {


            return new ArrayList<>();


        }




        try(ObjectInputStream input =
                    new ObjectInputStream(
                            new FileInputStream(backupFile)
                    )) {



            Object data =
                    input.readObject();



            if(data instanceof List<?>) {


                return (List<Task>) data;


            }



        }

        catch(IOException | ClassNotFoundException e) {


            throw new StorageException(
                    "Backup recovery failed.",
                    e
            );


        }



        return new ArrayList<>();

    }

}