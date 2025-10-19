    # Architecture Overview

    Core goals:
    - Normalize multiple media sources (Adapter).
    - Allow runtime switching of rendering strategy (Bridge).
    - Support on-the-fly feature plugins implemented as frame processors (Decorator-like chain).
    - Composite playlists containing files and sub-playlists (Composite).
    - Remote-proxy caching for stream performance (Proxy).
    - Provide a simple unified interface for playback and demo control (Facade).

    Main packages
    - core: Contains the Player Facade and Playlist Composite types.
    - sources: Concrete implementations of various media sources (local, remote, etc.).
    - adapters: SourceAdapter classes that normalize different source APIs into a common interface.
    - renderers: Contains Bridge implementations — e.g., RenderImplementation as the abstraction, and SoftwareRenderer or HardwareRenderer as concrete implementations.
    - plugins: Frame processors such as Watermark and Subtitle decorators, applied dynamically in a decorator chain.
    - proxy: The CachingProxy module providing remote caching and playback optimization.
