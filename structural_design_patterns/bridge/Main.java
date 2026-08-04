import java.util.*;

/*// ======= Interface for video quality =======
interface PlayQuality {
    void play(String title);
}

// Each class here represents a combination of platform and quality
class WebHDPlayer implements PlayQuality {
    public void play(String title) {
        // Web player plays in HD
        System.out.println("Web Player: Playing " + title + " in HD");
    }
}

class MobileHDPlayer implements PlayQuality {
    public void play(String title) {
        // Mobile player plays in HD
        System.out.println("Mobile Player: Playing " + title + " in HD");
    }
}

class SmartTVUltraHDPlayer implements PlayQuality {
    public void play(String title) {
        // Smart TV plays in Ultra HD
        System.out.println("Smart TV: Playing " + title + " in ultra HD");
    }
}

class Web4KPlayer implements PlayQuality {
    public void play(String title) {
        // Web player plays in 4K
        System.out.println("Web Player: Playing " + title + " in 4K");
    }
}

class Mobile4KPlayer implements PlayQuality {
    public void play(String title){
        //Mobile player plays in 4K
        System.out.println("Mobile Player: Playing "+ title + "in 4K")
    }
}*/ //subclasses explosion


interface VideoQuality{
    void load(String title);
}

class HDQuality implements VideoQuality{

    @Override
    public void load(String title){
        System.out.println("loading video : "+title+" in HD");
    }
}

class FourKQuality implements VideoQuality{

    @Override
    public void load(String title){
        System.out.println("loading video : "+title+" in 4k");
    }
}


class UltraHDQuality implements VideoQuality{

    @Override
    public void load(String title){
        System.out.println("loading video : "+title+" in Ultra HD");
    }
}

//Different platforms/players which are loosily coupled with VideoQuality (unlike above)

abstract class VideoPlayer{

    protected VideoQuality videoQuality;
    public VideoPlayer(VideoQuality videoQuality){
        this.videoQuality = videoQuality;
    }
    public abstract void play(String title);
}

class WebPlayer extends VideoPlayer{
    public WebPlayer(VideoQuality videoQuality){
        super(videoQuality);
    }

    @Override
    public void play(String title){
        System.out.println("WebPlayer platform : ");
        videoQuality.load(title);
    }
}


class MobilePlayer extends VideoPlayer{
    public MobilePlayer(VideoQuality videoQuality){
        super(videoQuality);
    }

    @Override
    public void play(String title){
        System.out.println("MobilePlayer platform : ");
        videoQuality.load(title);
    }
}

class SmartTVPlayer extends VideoPlayer{
    public SmartTVPlayer(VideoQuality videoQuality){
        super(videoQuality);
    }

    @Override
    public void play(String title){
        System.out.println("SmartTVPlayer platform : ");
        videoQuality.load(title);
    }
}



class Main{
    public static void main(String[] args){
        VideoPlayer webPlayer = new WebPlayer(new HDQuality());
        webPlayer.play("SSE A");//webPlayer with HD quality

        VideoPlayer webPlayer2 = new WebPlayer(new FourKQuality());
        webPlayer2.play("SSE B");//webPlayer with 4K quality

        VideoPlayer mobilePlayer = new MobilePlayer(new HDQuality());
        mobilePlayer.play("Ramayana");//mobilePlayer with HD quality
    }
}