from modular_media.core.playlist import Playlist
from modular_media.sources.local_file import LocalFileSource
from modular_media.sources.hls_stream import HLSStream
from modular_media.sources.remote_api import RemoteAPI

def main():
    playlist = Playlist()
    
    # Add some sample media sources
    local_file = LocalFileSource("sample_video.mp4")
    stream = HLSStream("https://example.com/stream.m3u8")
    remote_media = RemoteAPI("https://api.example.com/media/123")
    
    playlist.add(local_file)
    playlist.add(stream)
    playlist.add(remote_media)
    
    print("Playlist contents:")
    for item in playlist:
        print(f"- {item}")
