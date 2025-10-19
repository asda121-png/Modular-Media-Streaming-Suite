from abc import ABC, abstractmethod

class MediaSource(ABC):
    @abstractmethod
    def fetch(self):
        pass
