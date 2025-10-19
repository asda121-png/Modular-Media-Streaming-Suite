import sys
import os
import time

# Make the package importable when running this script directly from the project root.
# Adds the repository's `src` directory to sys.path (useful for demos/tests).
_HERE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SRC_PATH = os.path.join(_HERE)
if SRC_PATH not in sys.path:
    sys.path.insert(0, SRC_PATH)

from modular_media.core.types import Media
from modular_media.core.playlist import Playlist
from modular_media.core.player import MediaPlayer
from modular_media.sources.local_file import LocalFileSource
from modular_media.sources.remote_api import RemoteAPI
from modular_media.proxy.caching_proxy import RemoteCacheProxy
from modular_media.plugins.watermark import WatermarkDecorator
from modular_media.renderers.software import SoftwareImplementation
from modular_media.renderers.hardware import HardwareImplementation


def demo_live_playback():
    # 1) Create main playlist and sub-playlists (demonstrating Composite pattern)
    main_playlist = Playlist("Main Playlist")
    
    # Create a sub-playlist for local files
    local_playlist = Playlist("Local Media")
    local1 = LocalFileSource("video1.mp4")  # Mock files for demo
    local2 = LocalFileSource("video2.mp4")
    local_playlist.add(local1)
    local_playlist.add(local2)
    
    # Create a sub-playlist for remote streams
    remote_playlist = Playlist("Remote Media")
    remote1 = RemoteAPI("http://example.com/stream1")
    remote2 = RemoteAPI("http://example.com/stream2")
    cached_remote = RemoteCacheProxy(remote1)  # proxy for first remote stream
    remote_playlist.add(cached_remote)
    remote_playlist.add(remote2)
    
    # Add both sub-playlists to main playlist
    main_playlist.add(local_playlist)
    main_playlist.add(remote_playlist)
    
    print("=== Demonstrating Composite Pattern ===")
    print("Main playlist structure:")
    print(f"- {main_playlist}")
    print("  Sub-playlists:")
    for idx, item in enumerate(main_playlist):
        print(f"  - {item}")
        for sub_idx, sub_item in enumerate(item):
            print(f"    {sub_idx}: {sub_item}")
    print()

    # 2) Create player with bridge implementations
    player = MediaPlayer()
    software_impl = SoftwareImplementation()
    hardware_impl = HardwareImplementation()

    print("\nUsing software implementation first.")
    player.set_implementation(software_impl)

    # 3) Play the entire playlist structure to demonstrate composite pattern
    print("\nPlaying entire playlist structure:")
    player.render(main_playlist)

    # 4) Show decorator with a local file
    print("\nDemonstrating Decorator pattern with a local file:")
    first_local = local1  # Use the first local file
    print(f"Playing without watermark: {first_local}")
    player.render(first_local)

    print("\nToggling watermark ON:")
    watermarked = WatermarkDecorator(first_local, text="Demo © 2025")
    player.render(watermarked)

    # 5) Switch implementation and play remote media to show Bridge and Proxy patterns
    print("\nSwitching to hardware implementation for remote media (Bridge pattern):")
    player.set_implementation(hardware_impl)

    print(f"\nPlaying cached remote stream (Proxy pattern): {cached_remote}")
    player.render(cached_remote)

    print("\nLive demo finished.")

if __name__ == "__main__":
    try:
        demo_live_playback()
    except Exception as e:
        print("Demo encountered an error:", e)