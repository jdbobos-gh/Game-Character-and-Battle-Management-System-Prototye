public class TurnoverEvent extends GameEvent {
  public TurnoverEvent(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addTurnover();
  }
  @Override
  public String getDescription() {
    return player.getName() + " committed a turnover.";
  }
}
