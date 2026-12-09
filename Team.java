import java.util.*;

public class Team {
  private String teamName;
  private ArrayList<Player> players;
  public Team(String teamName) {
    this.teamName = teamName;
    players = new ArrayList<>();
  }
  public String getTeamName() {
    return teamName;
  }
  public ArrayList<Player> getPlayers() {
    return players;
  }
  public void addPlayer(Player player) {
    for(Player existing : players) {
      if(existing.getJerseyNumber() == player.getJerseyNumber()) {
        System.out.println("That jersey number is already registered.");
        return;
      }
    }
    players.add(player);
    System.out.println("Player added successfully.");
  }
  public void displayPlayers() {
    System.out.println("\n========== " + teamName + " Roster ==========");
    if(players.isEmpty()) {
      System.out.println("No players registered.");
      return;
    }
    for(Player player : players) {
      player.displayInfo();
    }
  }
}
