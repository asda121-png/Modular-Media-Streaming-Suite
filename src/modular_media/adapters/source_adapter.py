class MediaSourceAdapter:
    """
    Adapter to make any MediaSource compatible with Playlist
    """
    def __init__(self, media_source):
        self.media_source = media_source

    def play(self):
        # Call fetch and simulate playback
        self.media_source.fetch()
        print(f"Playing {self.media_source}")

    def __str__(self):
        return str(self.media_source)
