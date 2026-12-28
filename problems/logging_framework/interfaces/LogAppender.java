package interfaces;

import core.LogLevel;
import core.LogMessage;

public interface LogAppender {
    void append(LogMessage logMessage);

    void setLevel(LogLevel logLevel);

    LogLevel getLevel();

    boolean isEnabled(LogLevel logLevel);

    LogFormatter getFormatter();

    void setFormatter(LogFormatter logFormatter);

}
