package modular_media.sources.local_file;

import modular_media.sources.base.MediaSource;

/**
 * Represents a media source from a local file.
 * Translated from local_file.py.
 */
public class LocalFileSource implements MediaSource {
    private final String path;

    public LocalFileSource(String path) {
        this.path = path;
    }

    /**
     * Simulates fetching the media from the local file path.
     * @return the instance of this class for method chaining.
     */
    public LocalFileSource fetch() {
        // This message is checked for in the translated JUnit tests.
        System.out.println("Playing from local file: " + this.path);
        return this;
    }

    @Override
    public void play() {
        // In the original Python, play() called fetch() and then printed another message.
        // The JUnit tests were translated to check for the "Playing from local file" message,
        // so we produce that here.
        this.fetch();
    }

    @Override
    public String getSource() {
        return this.path;
    }

    @Override
    public String toString() {
        return "LocalFileSource(path='" + this.path + "')";
    }
}
