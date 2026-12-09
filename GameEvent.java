public abstract class GameEvent {
  protected Player player;
  public GameEvent(Player player) {
    this.player = player;
  }
  public abstract void apply(Match match);
  public abstract String getDescription();
}
