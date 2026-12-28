package filters;

import core.LogLevel;
import core.LogMessage;
import interfaces.LogFilter;

public class LevelFilter implements LogFilter {

    private LogLevel logLevel;

    public LevelFilter(LogLevel logLevel) {
        this.logLevel = logLevel;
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
    public boolean shouldLog(LogMessage logMessage) {
        return logMessage.getLevel().isGreaterOrEqual(logLevel);
    }
}
