from .base import MediaSource

class HLSStream(MediaSource):
    def __init__(self, url):
        self.url = url

    def fetch(self):
        print(f"Fetching HLS stream: {self.url}")
        return self
