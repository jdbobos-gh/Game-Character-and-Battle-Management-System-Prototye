public class BlockEvent extends GameEvent {
  public BlockEvent(Player player) {
    super(player);
  }
  @Override
  public void apply(Match match) {
    match.getStats(player).addBlock();
  }
  @Override
  public String getDescription() {
    return player.getName() + " recorded a block.";
  }
}
