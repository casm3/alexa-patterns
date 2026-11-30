package br.upe.alexapatterns.playback.observer;

import br.upe.alexapatterns.playback.event.PlaybackEvent;
import java.util.Optional;

/**
 * Guarda o ultimo evento recebido.
 */
public class PlaybackPanel implements PlaybackObserver {

  private PlaybackEvent ultimoEvento;

  @Override
  public void update(PlaybackEvent event) {
    ultimoEvento = event;
  }

  /**
   * Retorna o ultimo evento do painel.
   */
  public Optional<PlaybackEvent> getLatest() {
    return Optional.ofNullable(ultimoEvento);
  }
}