import unittest
import io
import sys

from modular_media.proxy.caching_proxy import RemoteCacheProxy
from modular_media.sources.local_file import LocalFileSource
from modular_media.adapters.source_adapter import MediaSourceAdapter


class ProxyTests(unittest.TestCase):
    def test_caching_behavior(self):
        buf = io.StringIO()
        sys_stdout = sys.stdout
        try:
            sys.stdout = buf
            media = MediaSourceAdapter(LocalFileSource("remote.mp3"))
            proxy = RemoteCacheProxy(media)
            proxy.play()  # should fetch
            proxy.play()  # should play from cache
        finally:
            sys.stdout = sys_stdout
        output = buf.getvalue()
        self.assertIn("Fetching remote media and caching", output)
        self.assertIn("Playing from cache", output)


if __name__ == "__main__":
    unittest.main()
