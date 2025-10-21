package modular_media.plugins.audio_equalizer;

import modular_media.plugins.base.MediaDecorator;
import modular_media.sources.base.MediaSource;

/**
 * A concrete decorator for applying an audio equalizer preset.
 */
public class AudioEqualizerDecorator extends MediaDecorator {
    private final String preset;

    public AudioEqualizerDecorator(MediaSource media, String preset) {
        super(media);
        this.preset = (preset != null && !preset.isEmpty()) ? preset : "Default";
    }

    @Override
    public void play() {
        System.out.println("Applying audio equalizer preset: " + this.preset);
        super.play();
    }
}
