package modular_media.adapters;

import modular_media.core.Media;
// Correct import path for MediaSource — adjust if your MediaSource has a different package
import modular_media.sources.base.MediaSource;

public class MediaSourceAdapter implements Media {
    private final MediaSource mediaSource;

    public MediaSourceAdapter(MediaSource mediaSource) {
        this.mediaSource = mediaSource;
    }

    @Override
    public void play() {
        mediaSource.play();
        System.out.println("Playing " + mediaSource.getSource());
    }

    @Override
    public String toString() {
        return mediaSource.getSource();
    }
}
