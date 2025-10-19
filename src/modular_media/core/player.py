from abc import ABC, abstractmethod
from ..renderers.software import RenderImplementation
from ..plugins.watermark import WatermarkDecorator
from ..plugins.subtitle_renderer import SubtitleDecorator
from ..proxy.caching_proxy import RemoteCacheProxy
from .playlist import Playlist
from .types import Media

class MediaRenderer(ABC):
    """Bridge Abstraction"""
    def __init__(self, implementation: RenderImplementation):
        self.implementation = implementation
    
    @abstractmethod
    def render(self, media):
        pass

class MediaPlayer(MediaRenderer):
    """Facade: Provides simplified interface to the media subsystem"""
    def __init__(self, implementation: RenderImplementation = None):
        super().__init__(implementation) if implementation else None
        self.current_playlist = None
        self._watermark_enabled = False
        self._subtitle_enabled = False
        self._watermark_text = "© 2025"
        self._subtitle_text = None
    
    def set_implementation(self, implementation: RenderImplementation):
        """Bridge pattern: Switch rendering implementation"""
        self.implementation = implementation
    
    def create_playlist(self, name: str = "New Playlist") -> Playlist:
        """Composite pattern: Create a new playlist"""
        return Playlist(name)
    
    def enable_watermark(self, text: str = None):
        """Decorator pattern: Enable watermark"""
        self._watermark_enabled = True
        if text:
            self._watermark_text = text
    
    def disable_watermark(self):
        """Decorator pattern: Disable watermark"""
        self._watermark_enabled = False
    
    def enable_subtitles(self, text: str = None):
        """Decorator pattern: Enable subtitles"""
        self._subtitle_enabled = True
        self._subtitle_text = text
    
    def disable_subtitles(self):
        """Decorator pattern: Disable subtitles"""
        self._subtitle_enabled = False
    
    def create_cached_source(self, remote_media) -> Media:
        """Proxy pattern: Create cached remote source"""
        return RemoteCacheProxy(remote_media)
    
    def render(self, media: Media):
        """Main facade method that coordinates all patterns"""
        # Apply decorators if enabled
        decorated_media = media
        if self._watermark_enabled:
            decorated_media = WatermarkDecorator(decorated_media, self._watermark_text)
        if self._subtitle_enabled:
            decorated_media = SubtitleDecorator(decorated_media, self._subtitle_text)
        
        # Use bridge pattern to render
        if self.implementation:
            self.implementation.do_render(decorated_media)
        else:
            decorated_media.play()
