package StructuralPattern;

// 1. Implementor Interface
interface VideoQuality {
    void load(String title);
}

// 2. Concrete Implementors
class HDQuality implements VideoQuality {
    @Override
    public void load(String title) {
        System.out.println("Streaming '" + title + "' in 1080p HD Quality.");
    }
}

class UltraHD4KQuality implements VideoQuality {
    @Override
    public void load(String title) {
        System.out.println("Streaming '" + title + "' in 4K Ultra HD Quality.");
    }
}

// 3. Abstraction (Contains the Bridge reference)
abstract class MediaPlayer {
    protected VideoQuality quality;

    public MediaPlayer(VideoQuality quality) {
        this.quality = quality;
    }

    public abstract void play(String title);
}

// 4. Refined Abstractions
class WebPlayer extends MediaPlayer {
    public WebPlayer(VideoQuality quality) {
        super(quality);
    }

    @Override
    public void play(String title) {
        System.out.print("[Web Browser] ");
        quality.load(title);
    }
}

class MobilePlayer extends MediaPlayer {
    public MobilePlayer(VideoQuality quality) {
        super(quality);
    }

    @Override
    public void play(String title) {
        System.out.print("[Mobile App] ");
        quality.load(title);
    }
}

// Client Code
public class Main6 {
    public static void main(String[] args) {
        // Play 4K video on Web
        MediaPlayer web4KPlayer = new WebPlayer(new UltraHD4KQuality());
        web4KPlayer.play("System Design Masterclass");

        // Play HD video on Mobile
        MediaPlayer mobileHDPlayer = new MobilePlayer(new HDQuality());
        mobileHDPlayer.play("Bridge Design Pattern Tutorial");
    }
}

