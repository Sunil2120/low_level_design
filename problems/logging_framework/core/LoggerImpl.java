package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import interfaces.LogAppender;
import interfaces.LogFilter;
import interfaces.Logger;

public class LoggerImpl implements Logger {

    private LogLevel logLevel;
    private final List<LogAppender> logAppenders;
    private final List<LogFilter> logFilters;
    private final String name;

    public LoggerImpl(String name, LogConfiguration logConfiguration) {
        this.name = name;
        logLevel = logConfiguration.getRootLevel();
        logAppenders = Collections.synchronizedList(new ArrayList<>());
        logFilters = Collections.synchronizedList(new ArrayList<>());
    }

    private synchronized void log(LogLevel logLevel, String message) {
        // check if message should be logged
        if (!logLevel.isGreaterOrEqual(this.logLevel))
            return;

        // create logMessage
        LogMessage logMessage = new LogMessage.LogMessageBuilder()
                .setLogLevel(logLevel)
                .setMessage(message)
                .setSource(getCallingClass())
                .build();

        // apply filters
        for (LogFilter filter : logFilters) {
            if (!filter.shouldLog(logMessage))
                return;
        }

        // send to all appenders
        for (LogAppender logAppender : logAppenders) {
            if (logAppender.isEnabled(logLevel)) {
                logAppender.append(logMessage);
            }
        }

    }

    @Override
    public synchronized void debug(String message) {
        log(LogLevel.DEBUG, message);
    }

    @Override
    public synchronized void info(String message) {
        log(LogLevel.INFO, message);
    }

    @Override
    public synchronized void error(String message) {
        log(LogLevel.ERROR, message);
    }

    @Override
    public synchronized void fatal(String message) {
        log(LogLevel.FATAL, message);
    }

    @Override
    public synchronized void warn(String message) {
        log(LogLevel.WARN, message);
    }

    @Override
    public synchronized void addAppenders(LogAppender appender) {
        this.logAppenders.add(appender);
    }

    @Override
    public synchronized void addLogFilters(LogFilter logFilter) {
        logFilters.add(logFilter);
    }

    @Override
    public synchronized void removeLogFilter(LogFilter logFilter) {
        logFilters.remove(logFilter);
    }

    @Override
    public synchronized void setLogLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    @Override
    public synchronized LogLevel getLogLevel() {
        return this.logLevel;
    }

    @Override
    public synchronized List<LogFilter> getFilters() {
        return this.logFilters;
    }

    @Override
    public synchronized List<LogAppender> getAppenders() {
        return this.logAppenders;
    }

    private String getCallingClass() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace.length > 3) {
                String className = stackTrace[3].getClassName();
                String methodName = stackTrace[3].getMethodName();
                return className + "." + methodName;
            }
        } catch (Exception e) {
            // Ignore exceptions in source detection
        }
        return "Unknown";
    }
}
