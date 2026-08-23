import java.util.*;

//Subject and Observers

//Observer Interface
interface Subscriber{
    //how to notify -> through calling a observer method
    void update(String videoTitle);

}

class EmailNotification implements Subscriber{
    private String emailId;

    public EmailNotification(String emailId){
        this.emailId = emailId;
    }

    @Override
    public void update(String videoTitle){
        System.out.println("Email Notification : " + emailId + "-> Video uploaded : "+videoTitle);
    }
}

class MobileNotification implements Subscriber{
    private String userName;

    public MobileNotification(String userName){
        this.userName = userName;
    }

    @Override
    public void update(String videoTitle){
        System.out.println("In-app Notification : " + userName + "-> Video uploaded : "+videoTitle);
    }
}

//Subject Interface
interface Channel{
    void subscribe(Subscriber subscriber);
    void unsubscribe(Subscriber subscribe);
    void notifySubscribers(String videoTitle);
}

class YoutubeChannel implements Channel{
    private List<Subscriber> subscribers = new ArrayList<>();
    private String channelName;

    public YoutubeChannel(String channelName){
        this.channelName = channelName;
    }

    @Override
    public void subscribe(Subscriber subscriber){
        this.subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber){
        this.subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(String videoTitle){
        for(Subscriber subscriber : this.subscribers){
            subscriber.update(videoTitle);//notifying observers
        }
    }

    public void uploadVideo(String videoTitle){
        notifySubscribers(videoTitle);
    }
}

class Main{
    public static void main(String[] args){
        YoutubeChannel youtubeChannel = new YoutubeChannel("Sunil Vlogs");
        //Dyanamic Subscription
        youtubeChannel.subscribe(new EmailNotification("anilms2120@gmail.com"));
        youtubeChannel.subscribe(new MobileNotification("Lavanya"));

        youtubeChannel.uploadVideo("A day in Japan");//notifying the observers
    }
}