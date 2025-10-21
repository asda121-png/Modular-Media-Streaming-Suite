package modular_media.core.playlist;

import modular_media.sources.base.MediaSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A composite object that holds a list of other MediaSource objects.
 * 
 * This class is the core of the Composite design pattern in this project. 
 * Because it implements the MediaSource interface itself, a Playlist can be passed
 * to a MediaPlayer just like a single media file. When play() is called on a 
 * playlist, it polymorphically calls play() on all the items it contains, which
 * may include other playlists.
 * 
 */
public class Playlist implements MediaSource, Iterable<MediaSource> {
    private final String name;
    private final List<MediaSource> items = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    public void add(MediaSource media) {
        this.items.add(media);
    }

    public void remove(MediaSource media) {
        this.items.remove(media);
    }

    @Override
    public void play() {
        System.out.println("=== Playing " + this.name + " ===");
        for (MediaSource item : this.items) {
            item.play(); // Polymorphic call to the item's play() method
        }
        System.out.println("=== End of " + this.name + " ===");
    }

    @Override
    public Iterator<MediaSource> iterator() {
        return this.items.iterator();
    }

    @Override
    public String getSource() {
        // For a playlist, we'll define its "source" as its name.
        return this.name;
    }

    @Override
    public String toString() {
        return this.name + " (" + this.items.size() + " items)";
    }
}
