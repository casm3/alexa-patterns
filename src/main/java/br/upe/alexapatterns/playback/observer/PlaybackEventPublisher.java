package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Requisito #3 - Observer: gerencia inscrições e publica eventos.
 */
public class PlaybackEventPublisher implements PlaybackPublisher {

  private final List<PlaybackObserver> observers = new ArrayList<>();

  @Override
  public void subscribe(PlaybackObserver observer) {
    Objects.requireNonNull(observer, "observer");
    if (!observers.contains(observer)) {
      observers.add(observer);
    }
  }

  @Override
  public void unsubscribe(PlaybackObserver observer) {
    observers.remove(observer);
  }

  @Override
  public void publish(PlaybackEvent event) {
    // copia a lista para que inscrições/remoções feitas por um observer
    // durante a notificação só valham no próximo evento
    List<PlaybackObserver> snapshot = List.copyOf(observers);
    for (PlaybackObserver observer : snapshot) {
      observer.update(event);
    }
  }
}
