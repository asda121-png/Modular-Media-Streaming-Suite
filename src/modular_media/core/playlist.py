from .types import Media

class Playlist(Media):  # Make Playlist implement Media interface
    def __init__(self, name="Playlist"):
        self.name = name
        self.items = []

    def add(self, media):
        """Add a media item or sub-playlist"""
        self.items.append(media)

    def remove(self, media):
        """Remove a media item or sub-playlist"""
        self.items.remove(media)

    def play(self):
        """Play all items in the playlist, including nested playlists"""
        print(f"=== Playing {self.name} ===")
        for item in self.items:
            item.play()
        print(f"=== End of {self.name} ===")

    def __iter__(self):
        return iter(self.items)

    def __str__(self):
        return f"{self.name} ({len(self.items)} items)"
