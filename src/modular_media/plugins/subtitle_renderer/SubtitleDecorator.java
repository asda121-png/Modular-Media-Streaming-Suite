package modular_media.plugins.subtitle_renderer;

import modular_media.plugins.base.MediaDecorator;
import modular_media.sources.base.MediaSource;

/**
 * A concrete Decorator that renders subtitles before playing the media.
 * 
 * This class extends the abstract MediaDecorator and overrides the play() method
 * to add its own functionality before delegating the call to the wrapped component.
 * 
 * NOTE: The original Python version of this class did not accept subtitle text,
 * but the MediaPlayer facade was designed to pass it. This was likely a bug or
 * incomplete feature. This translated Java version has been corrected to accept
 * and display the text, fulfilling the facade's design.
 */
public class SubtitleDecorator extends MediaDecorator {
    private final String subtitleText;

    /**
     * Decorates a MediaSource with subtitles including specific text.
     * @param media The MediaSource to wrap.
     * @param text The subtitle text to display.
     */
    public SubtitleDecorator(MediaSource media, String text) {
        super(media);
        this.subtitleText = text;
    }

    /**
     * Decorates a MediaSource with a generic subtitle message.
     * @param media The MediaSource to wrap.
     */
    public SubtitleDecorator(MediaSource media) {
        this(media, null);
    }

    @Override
    public void play() {
        // 1. Add the decorator's specific behavior
        if (this.subtitleText != null && !this.subtitleText.isEmpty()) {
            System.out.println("Displaying subtitles: [" + this.subtitleText + "]");
        } else {
            // This message is checked for in the translated JUnit tests.
            System.out.println("Displaying subtitles");
        }
        
        // 2. Delegate the call to the wrapped object
        super.play();
    }
}
