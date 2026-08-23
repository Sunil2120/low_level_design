import java.util.*;


class Video{
    private String title;

    public Video(String title){
        this.title = title;
    }

    public String getTitle(){
        return this.title;
    }
}

interface Playlist{
    PlaylistIterator createIterator();
    PlaylistIterator createReverseIterator();
}

class YTPlaylist implements Playlist{
    private List<Video> videos = new ArrayList<>();
    
    public void addVideo(Video video){
        videos.add(video);
    }


    @Override
    public PlaylistIterator createIterator(){
        return new YTPlaylistIterator(this.videos);
    }

    @Override
    public PlaylistIterator createReverseIterator(){
        return new YTPlaylistReverseIterator(this.videos);
    }
}

interface PlaylistIterator{
    boolean hasNext();
    Video next();

}

class YTPlaylistIterator implements PlaylistIterator {
    private int pos;
    private List<Video> videos;

    public YTPlaylistIterator(List<Video> videos){
        this.videos = videos;
        this.pos = 0;
    }

    @Override
    public boolean hasNext(){
        if(pos < videos.size()) return true;
        return false;
    }

    @Override
    public Video next(){
        return hasNext() ? videos.get(pos++) : null;
    }
}


class YTPlaylistReverseIterator implements PlaylistIterator {
    private int pos;
    private List<Video> videos;

    public YTPlaylistReverseIterator(List<Video> videos){
        this.videos = videos;
        this.pos = videos.size()-1;
    }

    @Override
    public boolean hasNext(){
        if(pos >= 0) return true;
        return false;
    }

    @Override
    public Video next(){
        return hasNext() ? videos.get(pos--) : null;
    }
}

class Main{
    public static void main(String[] args){
        YTPlaylist ytPlaylist = new YTPlaylist();

        ytPlaylist.addVideo(new Video("LLD"));
        ytPlaylist.addVideo(new Video("HLD"));
        ytPlaylist.addVideo(new Video("DSA"));

        //Iteration logic is exposed to the client
        //we can't have multiple different traversals
        /*for(Video video : ytPlaylist.getVideos()){
            System.out.println(video.getTitle());
        }*/

       //Client is responsible for creating Iterator -> wrong
       /*PlaylistIterator iterator = new YTPlaylistIterator(ytPlaylist.getVideos());
       while(iterator.hasNext()){
            System.out.println(iterator.next().getTitle());
       }*/

        //different types of traversals
        //hasNext() and next() is in client code which should be further abstracted
        PlaylistIterator iterator = ytPlaylist.createIterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next().getTitle());
        }

        System.out.println();

        PlaylistIterator riterator = ytPlaylist.createReverseIterator();
        while(riterator.hasNext()){
            System.out.println(riterator.next().getTitle());
        }


    }
}