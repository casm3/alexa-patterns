package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Requisito #3 - Observer: gerencia inscrições e publica eventos.
 */
public class PlaybackEventPublisher implements PlaybackPublisher {

  private final List<PlaybackObserver> subscribers = new ArrayList<>();

  @Override
  public void subscribe(PlaybackObserver observer) {
    if (!this.subscribers.contains(observer)) {
      this.subscribers.add(observer);
    }
  }

  @Override
  public void unsubscribe(PlaybackObserver observer) {
    this.subscribers.remove(observer);
  }

  @Override
  public void publish(PlaybackEvent event) {
    for (PlaybackObserver o : List.copyOf(this.subscribers)) {
      o.update(event);
    }
  }
}
