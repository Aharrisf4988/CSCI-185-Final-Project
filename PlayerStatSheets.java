

class StatSheet {
    private final String playerName;
    private final double points;
    private final double rebounds;
    private final double assists;
    private final double blocks;
    private final double steals;

    public StatSheet(String playerName, double points, double rebounds,
                       double assists, double blocks, double steals) {
        this.playerName = playerName;
        this.points = points;
        this.rebounds = rebounds;
        this.assists = assists;
        this.blocks = blocks;
        this.steals = steals;
    }

    public String getPlayerName() {
        return playerName;
    }

    public double getPoints() {
        return points;
    }

    public double getRebounds() {
        return rebounds;
    }

    public double getAssists() {
        return assists;
    }

    public double getBlocks() {
        return blocks;
    }

    public double getSteals() {
        return steals;
    }

    public double getRating() {
        return (points + rebounds + assists + blocks + steals) / 5;
    }
}