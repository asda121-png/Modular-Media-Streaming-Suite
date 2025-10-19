from abc import ABC, abstractmethod

class RenderImplementation(ABC):
    """Bridge Implementation Interface"""
    @abstractmethod
    def do_render(self, media):
        pass

class SoftwareImplementation(RenderImplementation):
    """Concrete Implementation A"""
    def do_render(self, media):
        print("Rendering using software implementation...")
        media.play()