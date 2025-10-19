import unittest
import io
import sys

from modular_media.core.playlist import Playlist
from modular_media.sources.local_file import LocalFileSource
from modular_media.adapters.source_adapter import MediaSourceAdapter


class PlaylistTests(unittest.TestCase):
    def test_add_and_iterate(self):
        local = MediaSourceAdapter(LocalFileSource("test.mp3"))
        playlist = Playlist("Test Playlist")
        playlist.add(local)
        items = list(playlist)
        self.assertEqual(len(items), 1)

    def test_play_outputs(self):
        # capture stdout to ensure play runs without raising
        buf = io.StringIO()
        sys_stdout = sys.stdout
        try:
            sys.stdout = buf
            local = MediaSourceAdapter(LocalFileSource("test.mp3"))
            playlist = Playlist("Test Playlist")
            playlist.add(local)
            playlist.play()
        finally:
            sys.stdout = sys_stdout
        output = buf.getvalue()
        self.assertIn("Fetching local file", output)


if __name__ == "__main__":
    unittest.main()
