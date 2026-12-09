import java.util.*;

public class Match {
  private Team schoolTeam;
  private Team opposingTeam;
  private HashMap<Player, PlayerStats> statistics;
  private ArrayList<GameEvent> eventHistory;
  private boolean active;
  public Match(Team schoolTeam, Team opposingTeam) {
    this.schoolTeam = schoolTeam;
    this.opposingTeam = opposingTeam;
    statistics = new HashMap<>();
    eventHistory = new ArrayList<>();
    for(Player player : schoolTeam.getPlayers()) {
      statistics.put(player, new PlayerStats());
    }
    for(Player player : opposingTeam.getPlayers()) {
      statistics.put(player, new PlayerStats());
    }
    active = true;
  }
  public boolean isActive() {
    return active;
  }
  public void endMatch() {
    active = false;
  }
  public Team getSchoolTeam() {
    return schoolTeam;
  }
  public Team getOpposingTeam() {
    return opposingTeam;
  }
  public PlayerStats getStats(Player player) {
    return statistics.get(player);
  }
  public void recordEvent(GameEvent event) {
    if(!active) {
      System.out.println("The match has already ended");
      return;
    }
    event.apply(this);
    eventHistory.add(event);
    System.out.println(event.getDescription());
  }
  public int getTeamScore(Team team) {
    int total = 0;
    for(Player player : team.getPlayers()) {
      total += statistics.get(player).getPoints();
    }
    return total;
  }
  public void displayScoreboard() {
    System.out.println("\n========== Scoreboard ==========");
    System.out.println(schoolTeam.getTeamName() + ": " + getTeamScore(schoolTeam));
    System.out.println(opposingTeam.getTeamName() + ": " + getTeamScore(opposingTeam));
    System.out.println("\n================================");
  }
  public void displayPlayerStats(Team team) {
    System.out.println("\n========== " + team.getTeamName() + " Statistics ==========");
    for(Player player : team.getPlayers()) {
      statistics.get(player).displayStats(player);
      System.out.println();
    }
  }
  public void displayEventHistory() {
    System.out.println("\n========== Match Event History ==========");
    if(eventHistory.isEmpty()) {
      System.out.println("No events recorded.");
      return;
    }
    for(int i = 0; i < eventHistory.size(); i++) {
      System.out.println((i + 1) + ". " + eventHistory.get(i).getDDescription());
    }
  }
}
