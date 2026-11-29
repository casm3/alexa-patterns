package br.upe.alexapatterns.assistant.command;

import br.upe.alexapatterns.playback.state.MusicPlayer;
import java.util.Objects;

/**
 * Requisito #5 - Command: pedido para continuar a reprodução.
 */
public class ResumeCommand implements PlaybackCommand {

  private final MusicPlayer player;

  public ResumeCommand(MusicPlayer player) {
    this.player = Objects.requireNonNull(player, "player");
  }

  @Override
  public void execute() {
    player.resume();
  }
}
