package interfaces;

import core.LogMessage;

public interface LogFormatter {

    void setPattern(String pattern);

    String getPattern();

    String format(LogMessage logMessage);

    void setDateFormat(String dateFormat);
}
