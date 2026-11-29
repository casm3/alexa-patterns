package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.ArrayList;
import java.util.List;

/** Registra todos os eventos recebidos, em ordem. */
public class PlaybackHistory implements PlaybackObserver {

  private final List<PlaybackEvent> events = new ArrayList<>();

  @Override
  public void update(PlaybackEvent event) {
    events.add(event);
  }

  /**
   * Devolve uma cópia não modificável dos eventos.
   *
   * @return eventos na ordem de chegada
   */
  public List<PlaybackEvent> getEvents() {
    return List.copyOf(events);
  }
}