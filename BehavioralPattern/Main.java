package BehavioralPattern;

import java.util.*;

// 1. Model Class: Represents a single item in the collection
class Video {
    private String title;
    private int durationSeconds;

    public Video(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title + " (" + durationSeconds + "s)";
    }
}

// 2. Iterator Interface: Defines standard traversal methods
interface VideoIterator {
    boolean hasNext();
    Video next();
}

// 3. Concrete Iterator 1: Sequential traversal (Standard Playback)
class SequentialVideoIterator implements VideoIterator {
    private List<Video> videos;
    private int position = 0;

    public SequentialVideoIterator(List<Video> videos) {
        this.videos = videos;
    }

    @Override
    public boolean hasNext() {
        return position < videos.size();
    }

    @Override
    public Video next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more videos in playlist.");
        }
        return videos.get(position++);
    }
}

// 4. Concrete Iterator 2: Shuffled traversal (Shuffle Playback)
class ShuffleVideoIterator implements VideoIterator {
    private List<Video> shuffledVideos;
    private int position = 0;

    public ShuffleVideoIterator(List<Video> videos) {
        this.shuffledVideos = new ArrayList<>(videos);
        Collections.shuffle(this.shuffledVideos);
    }

    @Override
    public boolean hasNext() {
        return position < shuffledVideos.size();
    }

    @Override
    public Video next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more videos in shuffled playlist.");
        }
        return shuffledVideos.get(position++);
    }
}

// 5. Aggregate / Collection Interface
interface Playlist {
    void addVideo(Video video);
    VideoIterator createSequentialIterator();
    VideoIterator createShuffleIterator();
}

// 6. Concrete Collection: YouTube Playlist hiding internal storage
class YouTubePlaylist implements Playlist {
    private List<Video> videos = new ArrayList<>();

    @Override
    public void addVideo(Video video) {
        videos.add(video);
    }

    @Override
    public VideoIterator createSequentialIterator() {
        return new SequentialVideoIterator(videos);
    }

    @Override
    public VideoIterator createShuffleIterator() {
        return new ShuffleVideoIterator(videos);
    }
}

// 7. Client Code
public class Main {
    public static void main(String[] args) {
        YouTubePlaylist striverLLDPlaylist = new YouTubePlaylist();
        striverLLDPlaylist.addVideo(new Video("1. SOLID Principles", 1800));
        striverLLDPlaylist.addVideo(new Video("2. Strategy Design Pattern", 1500));
        striverLLDPlaylist.addVideo(new Video("3. Observer Design Pattern", 1650));
        striverLLDPlaylist.addVideo(new Video("4. Iterator Design Pattern", 1400));

        System.out.println("--- Playing in Sequential Order ---");
        VideoIterator sequential = striverLLDPlaylist.createSequentialIterator();
        while (sequential.hasNext()) {
            System.out.println("Playing: " + sequential.next());
        }

        System.out.println("\n--- Playing in Shuffled Order ---");
        VideoIterator shuffle = striverLLDPlaylist.createShuffleIterator();
        while (shuffle.hasNext()) {
            System.out.println("Playing: " + shuffle.next());
        }
    }
}

