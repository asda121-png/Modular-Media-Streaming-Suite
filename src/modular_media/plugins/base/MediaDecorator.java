package modular_media.plugins.base;

import modular_media.sources.base.MediaSource;

/**
 * The abstract base class for all decorators (Decorator Pattern).
 * 
 * This class conforms to the MediaSource interface, allowing it to be a stand-in
 * for the object it wraps. It holds a reference to the wrapped MediaSource and,
 * by default, delegates all calls to it. Concrete decorators will extend this
 * class to add their own behavior before or after delegating the call.
 * 
 * Translated from MediaDecorator in plugins/base.py.
 */
public abstract class MediaDecorator implements MediaSource {
    protected MediaSource wrappedMedia;

    public MediaDecorator(MediaSource media) {
        this.wrappedMedia = media;
    }

    @Override
    public void play() {
        // Default behavior: delegate the call to the wrapped object.
        wrappedMedia.play();
    }

    @Override
    public String getSource() {
        // Delegate to the wrapped object.
        return wrappedMedia.getSource();
    }

    @Override
    public String toString() {
        // Delegate to the wrapped object.
        return wrappedMedia.toString();
    }
}
