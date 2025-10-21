package modular_media.renderers.hardware;

import modular_media.renderers.RenderImplementation;
import modular_media.sources.base.MediaSource;

/**
 * A concrete 'Implementation' for the Bridge pattern (Concrete Implementation B).
 * 
 * This class provides a hardware-based rendering strategy.
 * Translated from HardwareImplementation in hardware.py.
 */
public class HardwareImplementation implements RenderImplementation {
    
    @Override
    public void doRender(MediaSource media) {
        System.out.println("Rendering using hardware implementation...");
        media.play(); // Delegates the actual playing to the media source
    }
}
