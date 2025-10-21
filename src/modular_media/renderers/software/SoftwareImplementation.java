package modular_media.renderers.software;

import modular_media.renderers.RenderImplementation;
import modular_media.sources.base.MediaSource;

/**
 * A concrete 'Implementation' for the Bridge pattern (Concrete Implementation A).
 * 
 * This class provides a software-based rendering strategy.
 * Translated from SoftwareImplementation in software.py.
 */
public class SoftwareImplementation implements RenderImplementation {
    
    @Override
    public void doRender(MediaSource media) {
        System.out.println("Rendering using software implementation...");
        media.play(); // Delegates the actual playing to the media source itself
    }
}
