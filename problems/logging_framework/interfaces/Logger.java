package interfaces;

import java.util.List;

import core.LogLevel;

public interface Logger {
    void debug(String message);

    void info(String message);

    void error(String message);

    void fatal(String message);

    void warn(String message);

    void addAppenders(LogAppender appender);

    void addLogFilters(LogFilter logFilter);

    void removeLogFilter(LogFilter logFilter);

    void setLogLevel(LogLevel logLevel);

    LogLevel getLogLevel();

    List<LogFilter> getFilters();

    List<LogAppender> getAppenders();

}
