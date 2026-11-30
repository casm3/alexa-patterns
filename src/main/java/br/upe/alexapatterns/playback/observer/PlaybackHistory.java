package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Guarda o historico de eventos.
 */
public class PlaybackHistory implements PlaybackObserver {

  private final List<PlaybackEvent> eventos = new ArrayList<>();

  @Override
  public void update(PlaybackEvent event) {
    eventos.add(event);
  }

  /**
   * Retorna uma copia do historico.
   */
  public List<PlaybackEvent> getEvents() {
    return List.copyOf(eventos);
  }
}