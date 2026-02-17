package implementasi_pbo;
import java.util.*;

public class Button {
    private boolean clicked;

    public Button() {
        clicked = false;
    }

    public boolean isClicked() {
        return clicked;
    }

    public void setClicked(boolean clicked) {
        this.clicked = clicked;
    }
}