package core;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private Map<Integer, String> colorSounds = new HashMap<>();

    public SoundManager() {
        // Map color indices to resource paths in the package
        colorSounds.put(0, "/core/red.wav");
        colorSounds.put(1, "/core/green.wav");
        colorSounds.put(2, "/core/blue.wav");
        colorSounds.put(3, "/core/yellow.wav");
    }

    public void playSound(int colorIndex) {
        String resourcePath = colorSounds.get(colorIndex);
        if (resourcePath == null) {
            System.err.println("Sound resource not found for color index: " + colorIndex);
            return;
        }

        // Play asynchronously so UI thread isn't blocked
        new Thread(() -> {
            try (InputStream resStream = SoundManager.class.getResourceAsStream(resourcePath)) {
                if (resStream == null) {
                    System.err.println("Could not load sound resource: " + resourcePath);
                    return;
                }

                try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new BufferedInputStream(resStream))) {
                    Clip clip = AudioSystem.getClip();
                    clip.open(audioInputStream);
                    clip.start();

                    // Close the clip when done
                    clip.addLineListener(event -> {
                        if (event.getType() == LineEvent.Type.STOP) {
                            event.getLine().close();
                        }
                    });
                }
            } catch (Exception e) {
                System.err.println("Error playing sound resource " + resourcePath + ": " + e.getMessage());
            }
        }).start();
    }
}
