public class FreeThrow extends GameEvent {
  public FreeThrow(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addPoints(1);
  }
  @Override
  public String getDescription() {
    return player.getName() + " made a free throw.";
  }
}
