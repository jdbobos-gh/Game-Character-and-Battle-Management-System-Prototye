public class PlayerStats {
  private int points;
  private int rebounds;
  private int assists;
  private int steals;
  private int blocks;
  private int turnovers;
  private int fouls;
  public void addPoints(int points) {
    this.points += points;
  }
  public void addRebound() {
    rebounds++;
  }
  public void addAssist() {
    assists++;
  }
  public void addSteal() {
    steals++;
  }
  public void addBlock() {
    blocks++;
  }
  public void addTurnover() {
    turnovers++;
  }
  public void addFoul() {
    fouls++;
  }
  public int getPoints() {
    return points;
  }
  public void displayStats(Player player) {
    System.out.println("#" + player.getJerseyNumber() + " " + player.getName());
    System.out.println("Points: " + points);
    System.out.println("Rebounds: " + rebounds);
    System.out.println("Assists: " + assists);
    System.out.println("Steals: " + steals);
    System.out.println("Blocks: " + blocks);
    System.out.println("Turnovers: " + turnovers);
    System.out.println("Fouls: " + fouls);
  }
}
