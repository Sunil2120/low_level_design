package main;

import appenders.ConsoleAppender;
import appenders.FileAppender;
import core.LogConfiguration;
import core.LogLevel;
import core.LoggerImpl;
import filters.LevelFilter;
import interfaces.Logger;;

public class LoggingDemo {

    public static void main(String[] args) {
        System.out.println("Logging Framework Demo");

        try {
            LogConfiguration configuration = new LogConfiguration(LogLevel.DEBUG);
            Logger logger = new LoggerImpl("logger", configuration);

            // Filters
            logger.addLogFilters(new LevelFilter(LogLevel.DEBUG));

            // Appenders
            logger.addAppenders(new ConsoleAppender(LogLevel.DEBUG));
            logger.addAppenders(new FileAppender("errors.log"));

            System.out.println("ConsoleAppender Demo");

            logger.info("Sunil Info message");
            logger.debug("Sachin Deuug message");
            logger.error("Alert Error message");

        } catch (Exception ex) {
            System.err.println("Error : " + ex.getMessage());
        }
    }

}
