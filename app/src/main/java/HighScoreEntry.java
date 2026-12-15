public class HighScoreEntry {
    private String Name;
    private int Score;


    // 2. Default constructor
    public HighScoreEntry() {
        Name = "Unknown";
        Score = 0;

    }

    public HighScoreEntry(String newName, int newScore) {
        Name = newName;
        Score = newScore;
    }

    public String getName() {
        return Name;
    }

    public int getScore() {
        return Score;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setScore(int score) {
        Score = score;
    }

    @Override
    public String toString() {
        return "HighScoreEntry{" +
                "Name='" + Name + '\'' +
                ", Score=" + Score +
                '}';
    }
}
