package appenders;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import core.LogLevel;
import core.LogMessage;
import formatters.SimpleFormatter;
import interfaces.LogAppender;
import interfaces.LogFormatter;

public class FileAppender implements LogAppender {
    private LogLevel logLevel;
    private LogFormatter logFormatter;
    private String filePath;
    private PrintWriter writer;

    public FileAppender(String filePath) {
        this(LogLevel.DEBUG, filePath);
    }

    public FileAppender(LogLevel logLevel, String filePath) {
        this.logLevel = logLevel;
        this.logFormatter = new SimpleFormatter();
        this.filePath = filePath;
        initializeWriter();
    }

    private void initializeWriter() {
        try {
            this.writer = new PrintWriter(new FileWriter(filePath, true), true);
        } catch (IOException e) {
            System.err.println("Failed to initialize FileAppender for " + filePath + ": " + e.getMessage());
        }
    }

    @Override
    public void append(LogMessage logMessage) {
        if (!isEnabled(logMessage.getLevel())) {
            return;
        }

        try {
            String formattedMessage = logFormatter.format(logMessage);
            writer.println(formattedMessage);
            writer.flush();
        } catch (Exception ex) {
            System.err.println("Failed to write to a file " + filePath + ": " + ex.getMessage());
        }
    }

    @Override
    public void setLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    @Override
    public LogLevel getLevel() {
        return this.logLevel;
    }

    @Override
    public boolean isEnabled(LogLevel logLevel) {
        return logLevel.isGreaterOrEqual(this.logLevel);
    }

    @Override
    public LogFormatter getFormatter() {
        return this.logFormatter;
    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {
        this.logFormatter = logFormatter;
    }

}
