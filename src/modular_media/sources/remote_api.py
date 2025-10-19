from .base import MediaSource

class RemoteAPI(MediaSource):
    def __init__(self, endpoint):
        self.endpoint = endpoint

    def fetch(self):
        print(f"Fetching remote media from API: {self.endpoint}")
        return self

    def play(self):
        # Simulate fetching remote media and playing it
        self.fetch()
        print(f"Playing remote media from: {self.endpoint}")
