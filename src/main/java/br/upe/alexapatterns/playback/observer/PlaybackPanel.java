package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.Optional;

/** Guarda somente o último evento recebido. */
public class PlaybackPanel implements PlaybackObserver {

  private PlaybackEvent latest;

  @Override
  public void update(PlaybackEvent event) {
    this.latest = event;
  }

  /**
   * Devolve o último evento recebido.
   *
   * @return 
   */
  public Optional<PlaybackEvent> getLatest() {
    return Optional.ofNullable(latest);
  }
}