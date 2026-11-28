package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Requisito #3 - Observer: mantém a última atualização do painel.
 */
public class PlaybackPanel implements PlaybackObserver {

  private final List<PlaybackEvent> events = new ArrayList<>();

  @Override
  public void update(PlaybackEvent event) {
    this.events.add(event);
  }

  /**
   * Consulta a última atualização ou devolve Optional.empty antes do primeiro evento.
   */
  public Optional<PlaybackEvent> getLatest() {
    if (this.events.isEmpty()) {
      return Optional.empty();
    }

    PlaybackEvent event = this.events.get(this.events.size() - 1);
    return Optional.of(event);
  }
}
