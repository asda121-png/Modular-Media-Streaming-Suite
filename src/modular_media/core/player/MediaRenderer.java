package modular_media.core.player;

import modular_media.renderers.RenderImplementation;
import modular_media.sources.base.MediaSource;

/**
 * The 'Abstraction' in the Bridge design pattern. 
 * 
 * This abstract class defines the high-level control interface (render)
 * and maintains a reference to an object from the 'Implementation' hierarchy
 * (RenderImplementation). It decouples the player's control logic from the
 * platform-specific rendering logic.
 * 
 * Translated from the MediaRenderer class in player.py.
 */
public abstract class MediaRenderer {
    
    protected RenderImplementation implementation;

    /**
     * Initializes the renderer with a specific implementation.
     * @param implementation A concrete renderer implementation (e.g., software or hardware).
     */
    public MediaRenderer(RenderImplementation implementation) {
        this.implementation = implementation;
    }

    /**
     * Sets or changes the rendering implementation at runtime.
     * @param implementation The new renderer implementation to use.
     */
    public void setImplementation(RenderImplementation implementation) {
        this.implementation = implementation;
    }

    /**
     * The high-level rendering operation. The implementation of this method
     * will delegate the actual rendering work to the held 'implementation' object.
     * @param media The media source to be rendered.
     */
    public abstract void render(MediaSource media);
}
