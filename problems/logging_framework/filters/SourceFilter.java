package filters;

import core.LogLevel;
import core.LogMessage;
import interfaces.LogFilter;

public class SourceFilter implements LogFilter {

    private LogLevel logLevel;

    public SourceFilter(LogLevel logLevel) {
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
        return logMessage.getSource() != null && logMessage.getSource() != "";
    }
}
