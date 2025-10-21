package modular_media.sources.hls_stream;

import modular_media.sources.base.MediaSource;

/**
 * Represents a media source from an HLS stream URL.
 * Translated from hls_stream.py.
 */
public class HLSStream implements MediaSource {
    private final String url;

    public HLSStream(String url) {
        this.url = url;
    }

    /**
     * Simulates fetching the HLS stream.
     * @return the instance of this class for method chaining.
     */
    public HLSStream fetch() {
        System.out.println("Fetching HLS stream: " + this.url);
        return this;
    }

    @Override
    public void play() {
        // The original Python class was missing a play() method.
        // We add one here to satisfy the MediaSource interface, following the pattern
        // of the other source classes (fetch then print).
        this.fetch();
        System.out.println("Playing HLS stream from: " + this.url);
    }

    @Override
    public String getSource() {
        return this.url;
    }

    @Override
    public String toString() {
        return "HLSStream(url='" + this.url + "')";
    }
}
