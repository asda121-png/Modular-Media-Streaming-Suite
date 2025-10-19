import unittest
import io
import sys

from modular_media.renderers.software import SoftwareRenderer
from modular_media.renderers.hardware import HardwareRenderer
from modular_media.sources.local_file import LocalFileSource
from modular_media.plugins.subtitle_renderer import SubtitleDecorator


class DummyMedia:
    def __init__(self):
        self.played = False

    def play(self):
        self.played = True
        print("Dummy playing")



class RenderersAndPluginsTests(unittest.TestCase):
    def test_subtitle_decorator_calls_super(self):
        buf = io.StringIO()
        old = sys.stdout
        try:
            sys.stdout = buf
            base = LocalFileSource("song.mp3")
            decorated = SubtitleDecorator(base)
            decorated.play()
        finally:
            sys.stdout = old
        out = buf.getvalue()
        self.assertIn("Displaying subtitles", out)
        self.assertIn("Fetching local file", out)


if __name__ == '__main__':
    unittest.main()
