package br.upe.alexapatterns.playback.strategy;

import br.upe.alexapatterns.track.entity.Track;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Requisito #1 - Strategy: embaralha as faixas usando o gerador fornecido.
 */
public class ShuffledPlaybackStrategy implements PlaybackOrderStrategy {

  private final Random random;

  /**
   * Recebe o gerador utilizado no embaralhamento.
   */
  public ShuffledPlaybackStrategy(Random random) {
    this.random = Objects.requireNonNull(random, "random");
  }

  @Override
  public List<Track> order(List<Track> tracks) {
    List<Track> listOfTracks = new ArrayList<>(tracks);
    List<Track> shuffledList = new ArrayList<>();

    for (int i = 0; i < tracks.size(); i++) {
      int chosen = this.random.nextInt(listOfTracks.size());
      shuffledList.add(listOfTracks.remove(chosen));
    }

    return shuffledList;
  }
}
