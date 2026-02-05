package core;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameEngine {
    private List<Integer> pattern = new ArrayList<>(); // Collection requirement
    private int score = 0;
    private Random random = new Random();

    public void addNewColor() {
        pattern.add(random.nextInt(4));
    }

    public boolean verifySelection(List<Integer> playerInput) {
        for (int i = 0; i < playerInput.size(); i++) {
            if (!playerInput.get(i).equals(pattern.get(i))) return false;
        }
        if (playerInput.size() == pattern.size()) {
            score++;
            return true;
        }
        return true;
    }

    public List<Integer> getPattern() { return new ArrayList<>(pattern); }
    public int getScore() { return score; }
    public void reset() { pattern.clear(); score = 0; }
}