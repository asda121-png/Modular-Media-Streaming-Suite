from .base import MediaDecorator


class WatermarkDecorator(MediaDecorator):
    def __init__(self, media, text: str = None):
        super().__init__(media)
        self.text = text

    def play(self):
        if self.text:
            print(f"Applying watermark: {self.text}")
        else:
            print("Applying watermark")
        super().play()
