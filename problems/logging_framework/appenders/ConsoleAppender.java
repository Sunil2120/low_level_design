package appenders;

import java.io.PrintStream;

import core.LogLevel;
import core.LogMessage;
import formatters.SimpleFormatter;
import interfaces.LogAppender;
import interfaces.LogFormatter;

public class ConsoleAppender implements LogAppender {
    private LogLevel logLevel;
    private LogFormatter logFormatter;
    private PrintStream outputStream;

    public ConsoleAppender() {
        this(LogLevel.INFO);
    }

    public ConsoleAppender(LogLevel logLevel) {
        this.logLevel = logLevel;
        this.logFormatter = new SimpleFormatter();
        this.outputStream = System.out;
    }

    @Override
    public void append(LogMessage logMesssage) {
        if (!isEnabled(logMesssage.getLevel()))
            return;
        String formattedMessage = logFormatter.format(logMesssage);
        if (logMesssage.getLevel() == LogLevel.ERROR ||
                logMesssage.getLevel() == LogLevel.FATAL) {
            System.err.println(formattedMessage);
        } else {
            outputStream.println(formattedMessage);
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
