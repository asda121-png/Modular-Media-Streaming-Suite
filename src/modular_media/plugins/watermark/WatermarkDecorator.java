package modular_media.plugins.watermark;

import modular_media.plugins.base.MediaDecorator;
import modular_media.sources.base.MediaSource;

/**
 * A concrete Decorator that adds a watermark before playing the media.
 * 
 * This class extends the abstract MediaDecorator and overrides the play() method
 * to add its specific functionality (printing a watermark) before calling the
 * play() method of the wrapped component.
 * 
 * Translated from WatermarkDecorator in watermark.py.
 */
public class WatermarkDecorator extends MediaDecorator {
    private final String text;

    public WatermarkDecorator(MediaSource media, String text) {
        super(media);
        this.text = text;
    }

    @Override
    public void play() {
        // 1. Add the decorator's specific behavior
        if (this.text != null && !this.text.isEmpty()) {
            System.out.println("Applying watermark: " + this.text);
        } else {
            System.out.println("Applying watermark");
        }
        
        // 2. Delegate the call to the wrapped object
        super.play();
    }
}
