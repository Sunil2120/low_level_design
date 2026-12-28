package core;

import java.time.Instant;

public class LogMessage {
    private final Instant timestamp;
    private final LogLevel logLevel;
    private final String message;
    private final String source;

    // builder pattern

    public LogMessage(LogMessageBuilder builder) {
        this.timestamp = builder.timestamp;
        this.logLevel = builder.logLevel;
        this.message = builder.message;
        this.source = builder.source;
    }

    public LogLevel getLevel() {
        return this.logLevel;
    }

    public String getMessage() {
        return this.message;
    }

    public String getSource() {
        return this.source;
    }

    public Instant getTimeStamp() {
        return this.timestamp;
    }

    public static class LogMessageBuilder {
        private Instant timestamp;
        private LogLevel logLevel;
        private String message;
        private String source;

        public LogMessageBuilder setTimeStamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public LogMessageBuilder setLogLevel(LogLevel logLevel) {
            this.logLevel = logLevel;
            return this;
        }

        public LogMessageBuilder setMessage(String message) {
            this.message = message;
            return this;
        }

        public LogMessageBuilder setSource(String source) {
            this.source = source;
            return this;
        }

        public LogMessage build() {
            return new LogMessage(this);
        }

    }
}
