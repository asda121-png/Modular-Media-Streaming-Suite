package modular_media.sources.base;

/**
 * The core interface for any component that can be played by the MediaPlayer.
 * This contract is implemented by individual media sources (e.g., files, streams)
 * and also by composite playlists, allowing them to be treated uniformly.
 * 
 * This is the Java equivalent of the MediaSource Abstract Base Class from base.py,
 * adapted to better suit a Java-idiomatic, interface-based design.
 */
public interface MediaSource {

    /**
     * Plays the media. The specific implementation will handle the details of
     * fetching, decoding, and rendering the content.
     */
    void play();

    /**
     * Gets a string representation of the underlying source, such as a file path or a URL.
     * 
     * @return A string identifying the source of the media.
     */
    String getSource();
}
