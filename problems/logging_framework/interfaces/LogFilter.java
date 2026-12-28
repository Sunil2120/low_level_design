package interfaces;

import core.LogLevel;
import core.LogMessage;

public interface LogFilter {
    void setLevel(LogLevel logLevel);

    LogLevel getLevel();

    boolean shouldLog(LogMessage logMessage);

}
