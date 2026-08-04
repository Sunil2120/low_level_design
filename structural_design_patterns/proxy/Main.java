import java.util.*;

interface VideoDownloader{
    String downloadVideo(String videoUrl);
}

class RealVideoDownloader implements VideoDownloader{

    @Override
    public String downloadVideo(String videoUrl){
        //caching logic is missing
        //filtering logic is missing
        //access logic is missing
       
        String content = "Video content from " + videoUrl;
        return content;
    }
}

class ProxyVideoDownloader implements VideoDownloader{
    private RealVideoDownloader realVideoDownloader;
    private Map<String, String> cache;

    public ProxyVideoDownloader(){
        realVideoDownloader = new RealVideoDownloader();
        cache = new HashMap<>();
    }

    @Override
    public String downloadVideo(String videoUrl){
        if(cache.containsKey(videoUrl)){
            return cache.get(videoUrl);
        }
        System.out.println("caching is missing..");
        String content = realVideoDownloader.downloadVideo(videoUrl);
        cache.put(videoUrl, content);
        return content;
    }


}


class Main{
    public static void main(String[] args){
        /*RealVideoDownloader realVideoDownloader = new RealVideoDownloader();//I have access to real object directly(which is expension in creation) and no caching logic
        realVideoDownloader.downloadVideo("https://video.com/proxy-pattern");

        RealVideoDownloader realVideoDownloader2 = new RealVideoDownloader();//I am trying to download the same video
        realVideoDownloader2.downloadVideo("https://video.com/proxy-pattern");*/

        ProxyVideoDownloader proxyVideoDownloader = new ProxyVideoDownloader();

        System.out.println(proxyVideoDownloader.downloadVideo("https://video.com/proxy-pattern"));//user1 trying to download video

        System.out.println(proxyVideoDownloader.downloadVideo("https://video.com/proxy-pattern"));//user2 trying to download the same video
    }
}