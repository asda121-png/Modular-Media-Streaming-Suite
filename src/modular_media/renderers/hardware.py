from .software import RenderImplementation

class HardwareImplementation(RenderImplementation):
    """Concrete Implementation B"""
    def do_render(self, media):
        print("Rendering using hardware implementation...")
        media.play()