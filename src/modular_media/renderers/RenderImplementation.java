package modular_media.renderers;

import modular_media.sources.base.MediaSource;

/**
 * The 'Implementation' interface for the Bridge pattern, corresponding to
 * RenderImplementation in the Python code.
 * 
 * This interface decouples the abstraction (the MediaPlayer) from its
 * implementation (how media is actually rendered), allowing them to vary independently.
 */
public interface RenderImplementation {
    
    /**
     * Performs the actual rendering of the given media source.
     * @param media The MediaSource to be rendered.
     */
    void doRender(MediaSource media);
}
