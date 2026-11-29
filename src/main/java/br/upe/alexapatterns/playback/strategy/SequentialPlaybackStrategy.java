package br.upe.alexapatterns.playback.strategy;

import br.upe.alexapatterns.track.entity.Track;
import java.util.ArrayList;
import java.util.List;

/** Mantém as faixas na ordem original. */
public class SequentialPlaybackStrategy implements PlaybackOrderStrategy {

  @Override
  public List<Track> order(List<Track> tracks) {
    return new ArrayList<>(tracks);
  }
}