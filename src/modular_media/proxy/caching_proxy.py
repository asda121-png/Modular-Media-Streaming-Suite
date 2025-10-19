from modular_media.core.types import Media


class RemoteCacheProxy(Media):
    def __init__(self, remote_media):
        self.remote_media = remote_media
        self.cache = None

    def play(self):
        if not self.cache:
            print("Fetching remote media and caching")
            # simulate fetching and storing the remote media object or content
            self.cache = self.remote_media
        else:
            print("Playing from cache")
        # delegate play to the cached media object
        self.cache.play()
