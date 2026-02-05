package core;
import javax.swing.JButton;
import java.awt.Color;

public class SimonButton extends JButton {
    private Color originalColor;
    private Color darkColor;
    private int colorIndex;
    private SoundManager soundManager;

    public SimonButton(Color color, int colorIndex, SoundManager soundManager) {
        this.originalColor = color;
        this.darkColor = color.darker();
        this.colorIndex = colorIndex;
        this.soundManager = soundManager;
        this.setBackground(darkColor);
        this.setOpaque(true);
    }

    public void flash() {
        this.setBackground(originalColor);
        // Play the sound for this color
        if (soundManager != null) {
            soundManager.playSound(colorIndex);
        }
    }

    public Color getDarkColor() {
        return darkColor;
    }

    public int getColorIndex() {
        return colorIndex;
    }
}