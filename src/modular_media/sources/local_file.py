from .base import MediaSource

class LocalFileSource(MediaSource):
    def __init__(self, path):
        self.path = path

    def fetch(self):
        # Simulate fetching the media
        print(f"Fetching local file: {self.path}")
        return self

    def play(self):
        # Provide a simple play implementation that the player and decorators expect
        self.fetch()
        print(f"Playing local file: {self.path}")

    def __str__(self):
        return f"LocalFile: {self.path}"
