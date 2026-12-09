public class AssistEvent extends GameEvent {
  public AssistEvent(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addAssist();
  }
  @Override
  public String getDescription() {
    return player.getName() + " recorded an assist.";
  }
}
