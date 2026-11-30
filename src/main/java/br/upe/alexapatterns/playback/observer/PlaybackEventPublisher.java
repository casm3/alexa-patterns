package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Controla os observadores e envia os eventos.
 */
public class PlaybackEventPublisher implements PlaybackPublisher {

  private final List<PlaybackObserver> observers = new ArrayList<>();

  @Override
  public void subscribe(PlaybackObserver observer) {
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
    List<PlaybackObserver> copia = new ArrayList<>(observers);

    for (PlaybackObserver observer : copia) {
      observer.update(event);
    }
  }
}