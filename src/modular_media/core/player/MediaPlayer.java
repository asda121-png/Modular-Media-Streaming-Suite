package modular_media.core.player;

import modular_media.core.playlist.Playlist;
import modular_media.plugins.audio_equalizer.AudioEqualizerDecorator;
import modular_media.plugins.subtitle_renderer.SubtitleDecorator;
import modular_media.plugins.watermark.WatermarkDecorator;
import modular_media.proxy.RemoteCacheProxy;
import modular_media.renderers.RenderImplementation;
import modular_media.sources.base.MediaSource;

/**
 * The main Facade for the media system and a refined 'Abstraction' in the Bridge pattern.
 * 
 * This class provides a simplified, high-level interface for clients. It hides the
 * complexities of creating and chaining decorators, proxies, and other subsystems.
 * It coordinates the application of decorators and delegates rendering to the
 * current RenderImplementation.
 * 
 * Translated from the MediaPlayer class in player.py.
 */
public class MediaPlayer extends MediaRenderer {

    private boolean watermarkEnabled = false;
    private String watermarkText = "© 2025";
    private boolean subtitleEnabled = false;
    private String subtitleText = null;
    private boolean audioEqualizerEnabled = false;
    private String audioEqualizerPreset = "Rock";

    /**
     * Constructor to initialize the player with a specific rendering implementation.
     * @param implementation The rendering implementation to use.
     */
    public MediaPlayer(RenderImplementation implementation) {
        super(implementation);
    }

    /**
     * Default constructor. The rendering implementation must be set later.
     */
    public MediaPlayer() {
        super(null);
    }

    public Playlist createPlaylist(String name) {
        return new Playlist(name);
    }

    public void enableWatermark(String text) {
        this.watermarkEnabled = true;
        if (text != null && !text.isEmpty()) {
            this.watermarkText = text;
        }
    }

    public void disableWatermark() {
        this.watermarkEnabled = false;
    }

    public void enableSubtitles(String text) {
        this.subtitleEnabled = true;
        this.subtitleText = text;
    }

    public void disableSubtitles() {
        this.subtitleEnabled = false;
    }

    public void enableAudioEqualizer(String preset) {
        this.audioEqualizerEnabled = true;
        if (preset != null && !preset.isEmpty()) {
            this.audioEqualizerPreset = preset;
        }
    }

    public void disableAudioEqualizer() {
        this.audioEqualizerEnabled = false;
    }

    public MediaSource createCachedSource(MediaSource remoteMedia) {
        return new RemoteCacheProxy(remoteMedia);
    }

    @Override
    public void render(MediaSource media) {
        MediaSource finalMedia = media;
        
        // Apply decorators if they are enabled
        if (this.watermarkEnabled) {
            finalMedia = new WatermarkDecorator(finalMedia, this.watermarkText);
        }
        if (this.subtitleEnabled) {
            finalMedia = new SubtitleDecorator(finalMedia, this.subtitleText);
        }
        if (this.audioEqualizerEnabled) {
            finalMedia = new AudioEqualizerDecorator(finalMedia, this.audioEqualizerPreset);
        }
        
        // Use the bridge to render the (potentially decorated) media
        if (this.implementation != null) {
            this.implementation.doRender(finalMedia);
        } else {
            // Fallback if no implementation is set
            System.out.println("No renderer set. Playing directly.");
            finalMedia.play();
        }
    }
}
