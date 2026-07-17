package utility;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerUtility {

    private static final String LOG_FOLDER = "logs";
    private static final String LOG_FILE = "application.log";


    private LoggerUtility() {

    }



    public static void log(String message) {


        try {


            File folder = new File(LOG_FOLDER);


            if(!folder.exists()) {

                folder.mkdirs();

            }



            File file =
                    new File(
                            LOG_FOLDER
                                    + File.separator
                                    + LOG_FILE
                    );



            try(FileWriter writer =
                        new FileWriter(
                                file,
                                true
                        )) {



                writer.write(
                        "[" +
                        LocalDateTime.now()
                        +
                        "] "
                        +
                        message
                        +
                        "\n"
                );



            }



        }

        catch(IOException e) {


            System.out.println(
                    "Unable to write log."
            );


        }


    }

}