public class ReboundEvent extends GameEvent {
  public ReboundEvent(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addRebound();
  }
  @Override
  public String getDescription() {
    return player.getName() + " recorded a rebound.";
  }
}
