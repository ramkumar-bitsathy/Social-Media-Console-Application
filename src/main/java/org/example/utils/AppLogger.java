package org.example.utils;

import java.io.IOException;
import java.util.logging.*;

// Logger with single ton behaviour

public class AppLogger {
    private static Logger logger;

    private AppLogger() {}

    public static Logger getLogger() {
        if (logger == null) {
            logger = Logger.getLogger("AppLogger");

            try {
                // Log file handler (writes logs to file)
                FileHandler fileHandler = new FileHandler("app.log", true); // append = true
                fileHandler.setFormatter(new SimpleFormatter());

                logger.addHandler(fileHandler);
                logger.setLevel(Level.ALL); // you can use INFO, WARNING, etc.


                 Logger rootLogger = Logger.getLogger("");
                 for (Handler handler : rootLogger.getHandlers()) {
                     rootLogger.removeHandler(handler);
                 }

            } catch (IOException e) {
                logger.log(Level.SEVERE, "Failed to initialize log file handler", e);
            }
        }
        return logger;
    }
}
