public class StealEvent extends GameEvent {
  public StealEvent(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addSteal();
  }
  @Override
  public String getDescription() {
    return player.getName() + " recorded a steal.";
  }
}
