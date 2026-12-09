import java.util.*;

public class Main {
  static Scanner input = new Scanner(System.in);
  static Team schoolTeam;
  static Team opposingTeam;
  static Match currentMatch;
  public static void main(String[] args) {
    System.out.println("Game Character and Battle Management System");
    System.out.print("\nEnter school team name: ");
    schoolTeam = new Team(input.nextLine());
    System.out.print("\nEnter opposing team name: ");
    opposingTeam = new Team(input.nextLine());
    int choice;
    do {
      System.out.println("\n========== Main Menu ==========");
      System.out.println("1. Player Management");
      System.out.println("2. Team Rosters");
      System.out.println("3. Start Match");
      System.out.println("4. Match Operations");
      System.out.println("5. Exit");
      System.out.print("Choose: ");
      choice = input.nextInt();
      input.nextLine();
      switch(choice) {
        case 1:
          playerManagement();
          break;
        case 2:
          schoolTeam.displayPlayers();
          opposingTeam.displayPlayers();
          break;
        case 3:
          startMatch();
          break;
        case 4:
          matchOperations();
          break;
        case 5:
          System.out.println("Program terminated.");
          break;
        default:
          System.out.println("Invalid choice.");
      }
    } while(choice != 5);
  }
  static void playerManagement() {
    System.out.println("\n1. Add player to school team");
    System.out.println("2. Add player to opposing team");
    System.out.print("Choose: ");
    int choice = input.nextInt();
    input.nextLine();
    Team selectedTeam;
    if(choice == 1) {
      selectedTeam = schoolTeam;
    } else if(choice == 2) {
      selectedTeam = opposingTeam;
    } else {
      System.out.println("Invalid choice.");
      return;
    }
    System.out.print("Player name: ");
    String name = input.nextLine();
    System.out.print("Jersey number: ");
    int number = input.nextInt();
    input.nextLine();
    for(Player existingPlayer : selectedTeam.getPlayers()) {
      if(existingPlayer.getName().equalsIgnoreCase(name) && existingPlayer.getJerseyNumber() == number) {
        System.out.println("Error: This player and jersey number already exist on " + selectedTeam.getTeamName() + ".");
        return;
      }
    }
    System.out.print("Position: ");
    String position = input.nextLine();
    Player player = new Player(name, number, position);
    selectedTeam.addPlayer(player);
  }
  static void startMatch() {
    if(schoolTeam.getPlayers().isEmpty() || opposingTeam.getPlayers().isEmpty()) {
      System.out.println("Both teams must have registered players.");
      return;
    }
    if(currentMatch != null && currentMatch.isActive()) {
      System.out.println("A match is already active.");
      return;
    }
    currentMatch = new Match(schoolTeam, opposingTeam);
    System.out.println("\nMatch started!");
    currentMatch.displayScoreboard();
  }
  static void matchOperations() {
    if(currentMatch == null) {
      System.out.println("No match has been started.");
      return;
    }
    if(!currentMatch.isActive()) {
      System.out.println("The match has ended.");
      return;
    }
    int choice;
    do {
      System.out.println("\n========== Match Menu ==========");
      System.out.println("1. Record game event");
      System.out.println("2. Display scoreboard");
      System.out.println("3. Display school team statistics");
      System.out.println("4. Display opposing team statistics");
      System.out.println("5. Display event history");
      System.out.println("6. End match");
      System.out.println("0. Return");
      System.out.print("Choose: ");
      choice = input.nextInt();
      input.nextLine();
      switch(choice) {
        case 1:
          recordGameEvent();
          break;
        case 2:
          currentMatch.displayScoreboard();
          break;
        case 3:
          currentMatch.displayPlayerStats(schoolTeam);
          break;
        case 4:
          currentMatch.displayPlayerStats(opposingTeam);
          break;
        case 5:
          currentMatch.displayEventHistory();
          break;
        case 6:
          currentMatch.endMatch();
          System.out.println("Match ended.");
          currentMatch.displayScoreboard();
          break;
        case 0:
          break;
        default:
          System.out.println("Invalid choice.");
      }
    } while(choice != 0 && currentMatch.isActive());
  }
  static void recordGameEvent() {
    System.out.println("\nSelect team: ");
    System.out.println("1. " + schoolTeam.getTeamName());
    System.out.println("2. " + opposingTeam.getTeamName());
    System.out.print("Choose: ");
    int teamChoice = input.nextInt();
    input.nextLine();
    Team selectedTeam;
    if(teamChoice == 1) {
      selectedTeam = schoolTeam;
    } else if(teamChoice == 2) {
      selectedTeam = opposingTeam;
    } else {
      System.out.println("Invalid choice.");
      return;
    }
    selectedTeam.displayPlayers();
    System.out.print("\nEnter player's jersey number: ");
    int number = input.nextInt();
    input.nextLine();
    Player selectedPlayer = null;
    for(Player player : selectedTeam.getPlayers()) {
      if(player.getJerseyNumber() == number) {
        selectedPlayer = player;
        break;
      }
    }
    if(selectedPlayer == null) {
      System.out.println("Player not found.");
      return;
    }
    System.out.println("\nSelect event: ");
    System.out.println("1. Successful 2-point shot");
    System.out.println("2. Successful 3-point shot");
    System.out.println("3. Successful free throw");
    System.out.println("4. Rebound");
    System.out.println("5. Assist");
    System.out.println("6. Steal");
    System.out.println("7. Block");
    System.out.println("8. Turnover");
    System.out.println("9. Foul");
    System.out.print("Choose: ");
    int eventChoice = input.nextInt();
    input.nextLine();
    GameEvent event = null;
    switch(eventChoice) {
      case 1:
        event = new TwoPointShot(selectedPlayer);
        break;
      case 2:
        event = new ThreePointShot(selectedPlayer);
        break;
      case 3:
        event = new FreeThrow(selectedPlayer);
        break;
      case 4:
        event = new ReboundEvent(selectedPlayer);
        break;
      case 5:
        event = new AssistEvent(selectedPlayer);
        break;
      case 6:
        event = new StealEvent(selectedPlayer);
        break;
      case 7:
        event = new BlockEvent(selectedPlayer);
        break;
      case 8:
        event = new TurnoverEvent(selectedPlayer);
        break;
      case 9:
        event = new FoulEvent(selectedPlayer);
        break;
      default:
        System.out.println("Invalid event.");
        return;
    }
    currentMatch.recordEvent(event);
    currentMatch.displayScoreboard();
  }
}
