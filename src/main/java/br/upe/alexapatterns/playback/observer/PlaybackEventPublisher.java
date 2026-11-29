package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Requisito #3 - Observer: gerencia inscrições e publica eventos.
 */
public class PlaybackEventPublisher implements PlaybackPublisher {

  private final CopyOnWriteArrayList<PlaybackObserver> observers = new CopyOnWriteArrayList<>();

  @Override
  public void subscribe(PlaybackObserver observer) {
    Objects.requireNonNull(observer, "observer");
    observers.addIfAbsent(observer);
  }

  @Override
  public void unsubscribe(PlaybackObserver observer) {
    observers.remove(observer);
  }

  @Override
  public void publish(PlaybackEvent event) {
    for (PlaybackObserver observer : observers) {
      observer.update(event);
    }
  }
}
