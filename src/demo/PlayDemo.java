package demo;

// This is a complex demo script. All imported classes must be translated to Java.
import java.util.Scanner;
import modular_media.core.player.MediaPlayer;
import modular_media.core.playlist.Playlist;
import modular_media.plugins.audio_equalizer.AudioEqualizerDecorator;
import modular_media.plugins.subtitle_renderer.SubtitleDecorator;
import modular_media.plugins.watermark.WatermarkDecorator;
import modular_media.proxy.RemoteCacheProxy;
import modular_media.renderers.hardware.HardwareImplementation;
import modular_media.renderers.software.SoftwareImplementation;
import modular_media.sources.base.MediaSource; // Assuming a common interface for all playable items
import modular_media.sources.local_file.LocalFileSource;
import modular_media.sources.hls_stream.HLSStream;
import modular_media.sources.remote_api.RemoteAPI;


/**
 * A demonstration of the media player's features, translated from play_demo.py.
 */
public class PlayDemo {

    public static void main(String[] args) {
        try {
            demoPlaylist();
            demoFullFeatures();
        } catch (Exception e) {
            System.err.println("Demo encountered an error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void demoPlaylist() {
        // 1) Create main playlist and sub-playlists (Composite Pattern)
        // This assumes Playlist itself implements the MediaSource interface.
        Playlist mainPlaylist = new Playlist("Main Playlist");

        Playlist localPlaylist = new Playlist("Local Media");
        MediaSource local1 = new LocalFileSource("video1.mp4");
        MediaSource local2 = new LocalFileSource("video2.mp4");
        localPlaylist.add(local1);
        localPlaylist.add(local2);

        Playlist remotePlaylist = new Playlist("Remote Media");
        MediaSource remote1 = new RemoteAPI("https://api.example.com/media/123");
        MediaSource hlsStream = new HLSStream("https://test-streams.mux.dev/pts_summary/index.m3u8");
        MediaSource cachedRemote = new RemoteCacheProxy(remote1); // Proxy Pattern
        remotePlaylist.add(cachedRemote);
        remotePlaylist.add(hlsStream);

        mainPlaylist.add(localPlaylist);
        mainPlaylist.add(remotePlaylist);

        // 1.a) Display the assembled playlist structure
        System.out.println("=== Demonstrating Composite Pattern ====");
        System.out.println("Assembled playlist structure:");
        printPlaylistTree(mainPlaylist, "");
        System.out.println();
    }

    public static void demoFullFeatures() {
        // 2) Create player with bridge implementations (Bridge Pattern)
        MediaPlayer player = new MediaPlayer();
        SoftwareImplementation softwareImpl = new SoftwareImplementation();
        HardwareImplementation hardwareImpl = new HardwareImplementation();

        // Set the initial renderer
        player.setImplementation(softwareImpl);

        // 3) Demonstrate decorators (Decorator Pattern)
        System.out.println("\n==== Demonstrating Decorator Pattern ====");
        MediaSource local1 = new LocalFileSource("video1.mp4");
        System.out.println("Playing base media without any decorators: " + local1);
        player.render(local1);

        // Add decorators
        MediaSource decoratedMedia = new WatermarkDecorator(local1, "Demo © 2025");
        decoratedMedia = new SubtitleDecorator(decoratedMedia, "Non-interactive demo!");
        decoratedMedia = new AudioEqualizerDecorator(decoratedMedia, "Bass Boost");

        System.out.println("\nPlaying media with all decorators enabled:");
        player.render(decoratedMedia);

        // 4) Switch renderer and play remote cached stream (Bridge + Proxy)
        System.out.println("\n==== Demonstrating Bridge and Proxy Patterns ====");
        player.setImplementation(hardwareImpl);

        MediaSource remote1 = new RemoteAPI("https://api.example.com/media/123");
        MediaSource cachedRemote = new RemoteCacheProxy(remote1); // Proxy

        System.out.println("\nPlaying cached remote stream (Proxy pattern) - 1st time (Cache MISS):");
        player.render(cachedRemote);

        System.out.println("\nPlaying same cached remote stream - 2nd time (Cache HIT):");
        player.render(cachedRemote);

        System.out.println("\nDemo finished.");
    }

    /**
     * Helper method to recursively print the contents of a playlist.
     * This better demonstrates the Composite pattern's tree structure.
     * @param source The MediaSource to print.
     * @param indent The string used for indentation.
     */
    private static void printPlaylistTree(MediaSource source, String indent) {
        System.out.println(indent + "- " + source);
        if (source instanceof Playlist) {
            for (MediaSource item : (Playlist) source) {
                printPlaylistTree(item, indent + "  ");
            }
        }
    }
}