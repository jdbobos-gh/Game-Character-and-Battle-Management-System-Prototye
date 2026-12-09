public class ThreePointShot extends GameEvent {
  public ThreePointShot(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addPoints(3);
  }
  @Override
  public String getDescription() {
    return player.getName() + " made a 3-point shot.";
  }
}
