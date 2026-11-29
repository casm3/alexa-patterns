package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.Objects;
import java.util.Optional;

/**
 * Requisito #3 - Observer: mantém a última atualização do painel.
 */
public class PlaybackPanel implements PlaybackObserver {

  private volatile PlaybackEvent latest;

  @Override
  public void update(PlaybackEvent event) {
    this.latest = Objects.requireNonNull(event, "event");
  }

  public Optional<PlaybackEvent> getLatest() {
    return Optional.ofNullable(latest);
  }
}
