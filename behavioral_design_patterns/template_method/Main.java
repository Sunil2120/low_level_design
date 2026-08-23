

abstract class NotificationSender{

    //Template Method : final -> to prevent subclasses from overriding this method
    public final void send(String to, String message){
        
        //common methods
        rateLimitCheck(to);
        validateRecipient(to);
        message = formatMessage(message);
        preSendAuditLog(to, message);


        //customizable methods
        message = composeMessage(message);
        sendMessage(to, message);

        //Hook methods
        postSendAnalytics(to);
    }

    //Common Steps
    private void rateLimitCheck(String to){
        System.out.println("Checking rate limits for : "+ to);
    }

    private void validateRecipient(String to){
        System.out.println("Validating recipient: "+to);
    }

    private String formatMessage(String message){
        return message.trim();
    }

    private void preSendAuditLog(String to, String formatted){
        System.out.println("Logging before send: "+formatted + " to "+ to);
    }

    //Customisable steps by subclasses
    protected abstract String composeMessage(String formattedMessage);

    protected abstract void sendMessage(String to, String message);

    //Optional Hook Methods
    protected void postSendAnalytics(String to){
        System.out.println("Analytics updated for: " + to);
    }

}

class EmailNotification extends  NotificationSender{

    @Override
    protected String composeMessage(String formattedMessage){
        return "<html><body><p>" + formattedMessage + "</p></body></html>";
    }

    @Override
    protected void sendMessage(String to, String message){
        System.out.println("Sending EMAIL to " + to + " with content:\n" + message);
    }
}

class SMSNotification extends  NotificationSender{

    @Override
    protected String composeMessage(String formattedMessage){
        return "[SMS] " + formattedMessage;
    }

    @Override
    protected void sendMessage(String to, String message){
        System.out.println("Sending SMS to " + to + " with message: " + message);
    }

    @Override
    protected void postSendAnalytics(String to){
        System.out.println("Custom SMS analytics for: " + to);
    }

}


class Main{
    public static void main(String[] args){
        NotificationSender emailSender = new EmailNotification();
        emailSender.send("user123@gmail.com", "Hello World!");


        NotificationSender smsSender = new SMSNotification();
        smsSender.send("9535595113", "Hello World SMS");
    }
}

/*
Template Method Pattern
1) Skeleton of an algorithm is defined in the base class
2) Subclass overrides specific steps of the algorithm

Template method -> final method in base class
*/