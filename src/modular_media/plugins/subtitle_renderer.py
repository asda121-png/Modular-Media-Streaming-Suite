from .base import MediaDecorator

class SubtitleDecorator(MediaDecorator):
    def play(self):
        print("Displaying subtitles")
        super().play()
