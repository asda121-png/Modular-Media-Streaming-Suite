package modular_media.sources.remote_api;

import modular_media.sources.base.MediaSource;

/**
 * Represents a media source that is fetched from a remote API endpoint.
 * Translated from remote_api.py.
 */
public class RemoteAPI implements MediaSource {
    private final String endpoint;

    public RemoteAPI(String endpoint) {
        this.endpoint = endpoint;
    }

    /**
     * Simulates fetching the media from the remote endpoint.
     * @return the instance of this class for method chaining.
     */
    public RemoteAPI fetch() {
        System.out.println("Fetching remote media from API: " + this.endpoint);
        return this;
    }

    @Override
    public void play() {
        // Simulate fetching remote media and then playing it.
        this.fetch();
        System.out.println("Playing remote media from: " + this.endpoint);
    }

    @Override
    public String getSource() {
        return this.endpoint;
    }

    @Override
    public String toString() {
        return "RemoteAPI(endpoint='" + this.endpoint + "')";
    }
}
