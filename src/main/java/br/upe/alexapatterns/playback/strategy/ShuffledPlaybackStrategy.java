package br.upe.alexapatterns.playback.strategy;

import br.upe.alexapatterns.track.entity.Track;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Embaralha as faixas usando o Random recebido. */
public class ShuffledPlaybackStrategy implements PlaybackOrderStrategy {

  private final Random random;

  /**
   * Cria a estratégia com a fonte de aleatoriedade informada.
   *
   * @param random gerador usado no sorteio
   */
  public ShuffledPlaybackStrategy(Random random) {
    this.random = random;
  }

  @Override
  public List<Track> order(List<Track> tracks) {
    List<Track> copy = new ArrayList<>(tracks);
    Collections.shuffle(copy, random);
    return copy;
  }
}