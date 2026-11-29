package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.Optional;

/**
 * Requisito #3 - Observer: mantém a última atualização do painel.
 */
public class PlaybackPanel implements PlaybackObserver {

  private PlaybackEvent playbackEvent;

  @Override
  public void update(PlaybackEvent event) {
    this.playbackEvent = event;
  }

  /**
   * Consulta a última atualização ou devolve Optional.empty antes do primeiro evento.
   */
  public Optional<PlaybackEvent> getLatest() {
    return Optional.ofNullable(playbackEvent);
  }
}
