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
        runLiveDemo();
    }

    public static void runLiveDemo() {
        System.out.println("======== Starting Live Media Player Demo ========");
        Scanner scanner = new Scanner(System.in);

        // --- Step 1: Assembling a playlist (Composite Pattern) ---
        System.out.println("\n[1] Assembling a playlist using the Composite pattern...");
        Playlist mainPlaylist = new Playlist("Main Playlist");

        Playlist localPlaylist = new Playlist("Local Media");
        localPlaylist.add(new LocalFileSource("video1.mp4"));
        localPlaylist.add(new LocalFileSource("video2.mp4"));

        Playlist remotePlaylist = new Playlist("Remote Media");
        MediaSource remote1 = new RemoteAPI("https://api.example.com/media/123");
        MediaSource cachedRemote = new RemoteCacheProxy(remote1); // Prepare for Proxy demo
        remotePlaylist.add(cachedRemote);
        remotePlaylist.add(new HLSStream("https://test-streams.mux.dev/pts_summary/index.m3u8"));

        mainPlaylist.add(localPlaylist);
        mainPlaylist.add(remotePlaylist);

        System.out.println("Assembled playlist structure:");
        printPlaylistTree(mainPlaylist, "");

        // --- Setup Player and Renderers (Bridge Pattern) ---
        MediaPlayer player = new MediaPlayer();
        SoftwareImplementation softwareImpl = new SoftwareImplementation();
        HardwareImplementation hardwareImpl = new HardwareImplementation();
        player.setImplementation(softwareImpl); // Start with software rendering
        System.out.println("\nPlayer created. Initial renderer: SoftwareImplementation.");

        // --- Step 2: Toggling a decorator (Decorator & Facade Pattern) ---
        System.out.println("\n[2] Toggling a feature using the Decorator");
        System.out.print("Enable watermark? (ON/OFF): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("ON")) {
            player.enableWatermark("Live Demo Watermark");
            System.out.println("Watermark enabled.");
        } else {
            System.out.println("Watermark disabled.");
        }

        System.out.print("Enable subtitles? (ON/OFF): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("ON")) {
            player.enableSubtitles("This is a live demo subtitle!");
            System.out.println("Subtitles enabled.");
        } else {
            System.out.println("Subtitles disabled.");
        }

        System.out.print("Enable audio equalizer? (ON/OFF): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("ON")) {
            player.enableAudioEqualizer("Rock");
            System.out.println("Audio equalizer enabled (Rock preset).");
        } else {
            System.out.println("Audio equalizer disabled.");
        }

        System.out.println("\nPlaying a local file with the selected features...");
        player.render(new LocalFileSource("local_demo.mp4"));

        // --- Step 3: Switching the renderer (Bridge Pattern) ---
        System.out.println("\n[3] Switching renderer at runtime using the Bridge pattern...");
        player.setImplementation(hardwareImpl);
        System.out.println("Renderer switched to: HardwareImplementation.");

        // --- Step 4: Playing a remote cached stream (Proxy Pattern) ---
        System.out.println("\n[4] Playing a remote stream with caching using the Proxy pattern...");

        System.out.println("\nPlaying remote stream for the first time (Cache MISS):");
        player.render(cachedRemote);

        System.out.println("\nPlaying the same remote stream again (Cache HIT):");
        player.render(cachedRemote);

        System.out.println("\n======== Live Demo Finished ========");
    }

    // --- The original demo methods are kept below for reference but are no longer called ---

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

    public static void demoFullFeatures() {
        // ... original method content ...
    }

    public static void demoInteractive() {
        // ... original method content ...
    }

    public static void demoPlaylist() {
        // ... original method content ...
    }
}