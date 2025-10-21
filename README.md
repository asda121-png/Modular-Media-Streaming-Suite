 HEAD
# modular-media-suite
Refactored media player using structural design patterns

# Modular Media Suite

This project shows how different structural design patterns can be used to improve a basic media player and turn it into a modular and easy-to-extend media suite. It uses five structural patterns: Bridge, Composite, Decorator, Proxy, and Adapter.

Structural Patterns Used:
- **Bridge Pattern**: Separates the “what to do” (abstraction) from “how it is done” (implementation)
- **Composite Pattern**: Lets playlists and single media items be treated the same way
- **Decorator Pattern**: Adds extra features (like watermarking) without changing the original class
- **Proxy Pattern**: Improves performance by caching remote media
- **Adapter Pattern**: Allows different or old media sources to work with one common interface

Main Features:
- Flexible rendering system with separated logic (Bridge)
- Playlist structure that can include other playlists or media files (Composite)
- Add-on features such as watermarking at runtime (Decorator)
- Automatic caching for remote media (Proxy)
- One unified way to use different media sources (Adapter)


How to Run the Project

This project uses Apache Maven to manage dependencies and build the source code.

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Apache Maven

### Running the Demo
1. Open a terminal or command prompt.
2. Navigate to the root directory of the `modular_media_suite` project (e.g., `d:\2025-2026 1st Semester\Integration 2\Laboratory 2 JAVA\modular_media_suite`).
3. Compile the project and run the main demo class:

```sh
mvn compile exec:java -Dexec.mainClass="demo.PlayDemo"
```

### Running Tests
To run the unit tests, execute the following command from the project's root directory:

```sh
mvn test
```

