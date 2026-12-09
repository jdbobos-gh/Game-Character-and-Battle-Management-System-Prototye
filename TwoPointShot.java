public class TwoPointShot extends GameEvent {
  public TwoPointShot(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addPoints(2);
  }
  @Override
  public String getDescription() {
    return player.getName() + " made a 2-point shot.";
  }
}
