package pt.iscte.poo.game;

public class HighScore implements Comparable<HighScore> {
    private String playerName;
    private Time time;

    public HighScore(String playerName, Time time) {
        this.playerName = playerName;
        this.time = time;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Time getTime() {
        return time;
    }

    @Override
    public String toString() {
        return playerName + ";" + time;
    }

    @Override
    public int compareTo(HighScore other) {
        return this.time.compareTo(other.time);
    }
}

