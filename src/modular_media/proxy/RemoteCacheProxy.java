package modular_media.proxy;

import modular_media.sources.base.MediaSource;

/**
 * A Proxy that provides a cache for a remote media source (Proxy Pattern).
 * 
 * This class acts as a surrogate or placeholder for another object to control
 * access to it. On the first play() call, it will "fetch" the real media object
 * and cache it. Subsequent calls will use the cached version, saving the cost
 * of fetching it again.
 * 
 * Translated from RemoteCacheProxy in caching_proxy.py.
 */
public class RemoteCacheProxy implements MediaSource {
    private final MediaSource remoteMedia; // The "Real Subject" the proxy represents
    private MediaSource cache = null;

    public RemoteCacheProxy(MediaSource remoteMedia) {
        this.remoteMedia = remoteMedia;
    }

    @Override
    public void play() {
        if (this.cache == null) {
            // This message is checked for in the translated JUnit tests.
            System.out.println("Fetching remote media and caching");
            // In a real system, this would involve downloading and storing content.
            // Here, we just cache the object reference for simplicity.
            this.cache = this.remoteMedia;
        } else {
            // This message is also checked for in the tests.
            System.out.println("Playing from cache");
        }
        // The request is always delegated to the (now cached) real object.
        this.cache.play();
    }

    @Override
    public String getSource() {
        // The proxy remains transparent about the original source.
        return remoteMedia.getSource();
    }

    @Override
    public String toString() {
        return "CachedProxy(for=" + remoteMedia.toString() + ")";
    }
}
