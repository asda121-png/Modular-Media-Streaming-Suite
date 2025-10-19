from abc import ABC, abstractmethod

# Base Media Interface
class Media(ABC):
    @abstractmethod
    def play(self):
        pass
