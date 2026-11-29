package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/** Gerencia inscrições e notifica os observadores. */
public class PlaybackEventPublisher implements PlaybackPublisher {

  private final Set<PlaybackObserver> observers = new LinkedHashSet<>();

  @Override
  public void subscribe(PlaybackObserver observer) {
    observers.add(observer);
  }

  @Override
  public void unsubscribe(PlaybackObserver observer) {
    observers.remove(observer);
  }

  @Override
  public void publish(PlaybackEvent event) {
    for (PlaybackObserver observer : new ArrayList<>(observers)) {
      observer.update(event);
    }
  }
}