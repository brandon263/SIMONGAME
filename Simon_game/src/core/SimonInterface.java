package core;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SimonInterface extends JFrame {
    private GameEngine engine = new GameEngine();
    private ScoreManager<Integer> scores = new ScoreManager<>();
    private SoundManager soundManager = new SoundManager();
    private SimonButton[] buttons = new SimonButton[4];
    private JLabel scoreLabel;
    private JLabel topScoresLabel;
    private List<Integer> playerInput = new ArrayList<>();
    private boolean isPlayingPattern = false;

    public SimonInterface() {
        setTitle("Simon GAME");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 500);
        setLayout(new BorderLayout());
        
        // Create
        // game panel with buttons
        JPanel gamePanel = new JPanel(new GridLayout(2, 2));
        
        // Initialize buttons with colors and sound manager
        buttons[0] = new SimonButton(Color.RED, 0, soundManager);           // Red (index 0)
        buttons[1] = new SimonButton(Color.GREEN, 1, soundManager);         // Green (index 1)
        buttons[2] = new SimonButton(Color.BLUE, 2, soundManager);          // Blue (index 2)
        buttons[3] = new SimonButton(Color.YELLOW, 3, soundManager);        // Yellow (index 3)
        
        // Add buttons to the game panel
        for (int i = 0; i < buttons.length; i++) {
            final int colorIndex = i;
            gamePanel.add(buttons[i]);
            buttons[i].addActionListener(e -> handleButtonClick(colorIndex));
        }
        
        // Create control panel
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        
        scoreLabel = new JLabel("Current Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        controlPanel.add(scoreLabel);
        
        topScoresLabel = new JLabel("Top Scores: ");
        topScoresLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        controlPanel.add(topScoresLabel);
        
        JButton startButton = new JButton("Start Game");
        startButton.addActionListener(e -> startGame());
        controlPanel.add(startButton);
        
        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> resetGame());
        controlPanel.add(resetButton);
        
        // Add panels to frame
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
    }

    private void startGame() {
        engine.reset();
        playerInput.clear();
        playSequence();
    }

    private void playSequence() {
        engine.addNewColor();
        isPlayingPattern = true;
        playerInput.clear();
        updateScoreDisplay();

        // Play the pattern with delays
        List<Integer> pattern = engine.getPattern();
        for (int i = 0; i < pattern.size(); i++) {
            // FIX: Create a final copy of 'i' inside the loop
            final int currentStep = i;

            int delay = i * 600;
            // Use 'currentStep' instead of 'i'
            Timer timer = new Timer(delay, e -> flashButton(pattern.get(currentStep)));
            timer.setRepeats(false);
            timer.start();
        }

// Allow player input after pattern finishes
        int totalDelay = pattern.size() * 600 + 600;
        Timer enableInputTimer = new Timer(totalDelay, e -> isPlayingPattern = false);
        enableInputTimer.setRepeats(false);
        enableInputTimer.start();
    }

    private void flashButton(int colorIndex) {
        SimonButton button = buttons[colorIndex];
        button.flash();
        
        // Revert color after 300ms
        Timer revertTimer = new Timer(300, e -> {
            button.setBackground(button.getBackground().darker());
        });
        revertTimer.setRepeats(false);
        revertTimer.start();
    }

    private void handleButtonClick(int colorIndex) {
        if (isPlayingPattern) return;
        
        // Flash the button when clicked
        flashButton(colorIndex);
        
        // Add to player input
        playerInput.add(colorIndex);
        
        // Verify the selection
        if (!engine.verifySelection(playerInput)) {
            JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + engine.getScore());
            scores.addScore(engine.getScore());
            updateScoreDisplay();
            engine.reset();
            playerInput.clear();
            return;
        }
        
        // If player completed the pattern, play next round
        if (playerInput.size() == engine.getPattern().size()) {
            isPlayingPattern = true;
            Timer nextRoundTimer = new Timer(1000, e -> playSequence());
            nextRoundTimer.setRepeats(false);
            nextRoundTimer.start();
        }
    }

    private void resetGame() {
        engine.reset();
        playerInput.clear();
        isPlayingPattern = false;
        updateScoreDisplay();
    }

    private void updateScoreDisplay() {
        scoreLabel.setText("Current Score: " + engine.getScore());
        List<Integer> topScores = scores.getTopScores();
        StringBuilder scoresText = new StringBuilder("Top Scores: ");
        for (int i = 0; i < topScores.size(); i++) {
            scoresText.append(topScores.get(i));
            if (i < topScores.size() - 1) scoresText.append(", ");
        }
        topScoresLabel.setText(scoresText.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimonInterface().setVisible(true));
    }
}