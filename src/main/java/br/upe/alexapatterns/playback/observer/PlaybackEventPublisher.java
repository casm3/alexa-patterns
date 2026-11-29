package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Requisito #3 - Observer: gerencia inscrições e publica eventos.
 */
public class PlaybackEventPublisher implements PlaybackPublisher {
  private final List<PlaybackObserver> observerList = new ArrayList<PlaybackObserver>();

  @Override
  public void subscribe(PlaybackObserver observer) {
    if (!observerList.contains(observer)) {
      observerList.add(observer);
    }
  }

  @Override
  public void unsubscribe(PlaybackObserver observer) {
    observerList.remove(observer);
  }

  @Override
  public void publish(PlaybackEvent event) {
    List<PlaybackObserver> list = List.copyOf(observerList);
    for (PlaybackObserver observer : list) {
      observer.update(event);
    }
  }
}
