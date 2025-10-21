

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

// Assuming these classes will be created in their corresponding Java packages
import modular_media.core.playlist.Playlist;
import modular_media.sources.local_file.LocalFileSource;
import modular_media.adapters.MediaSourceAdapter;
import modular_media.sources.base.MediaSource; // Assuming a common base interface

/**
 * Tests for the Playlist class, translated from Python's unittest.
 * Note: This requires JUnit 5 to be on the classpath.
 */
public class TestPlaylist {

    @Test
    public void testAddAndIterate() {
        MediaSource local = new LocalFileSource("test.mp3");
        Playlist playlist = new Playlist("Test Playlist");
        playlist.add(local);

        // In Java, we can iterate over the playlist and collect items into a List.
        // This assumes the Playlist class will implement the Iterable<MediaSource> interface.
        List<MediaSource> items = new ArrayList<>();
        playlist.forEach(items::add);

        assertEquals(1, items.size(), "Playlist should contain one item after adding one.");
    }

    @Test
    public void testPlayOutputs() {
        // Capture standard output to verify play() method's output.
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(outContent));

            MediaSource local = new LocalFileSource("test.mp3");
            Playlist playlist = new Playlist("Test Playlist");
            playlist.add(local);
            playlist.play(); // This assumes Playlist.play() iterates and plays each source.

        } finally {
            System.setOut(originalOut);
        }

        String output = outContent.toString();

        // Verify that the output contains the expected message from the media source.
        // The original Python test checked for "Fetching local file".
        assertTrue(output.contains("Playing from local file"), "Playlist play() should trigger the play() method of its media sources.");
    }
}
