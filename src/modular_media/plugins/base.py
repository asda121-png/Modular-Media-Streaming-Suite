from modular_media.core.types import Media


class MediaDecorator(Media):
    def __init__(self, media):
        self.media = media

    def play(self):
        self.media.play()
