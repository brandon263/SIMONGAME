package core;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ScoreManager<T extends Comparable<T>> {
    private List<T> topScores = new ArrayList<>();

    public void addScore(T score) {
        topScores.add(score);
        Collections.sort(topScores, Collections.reverseOrder());
        if (topScores.size() > 10) {
            topScores = topScores.subList(0, 10);
        }
    }

    public List<T> getTopScores() { return topScores; }
}