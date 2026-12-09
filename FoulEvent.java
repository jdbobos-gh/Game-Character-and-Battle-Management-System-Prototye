public class FoulEvent extends GameEvent {
  public FoulEvent(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addFoul();
  }
  @Override
  public String getDescription() {
    return player.getName() + " committed a foul.";
  }
}
