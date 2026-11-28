package br.upe.alexapatterns.playlist.iterator;

import br.upe.alexapatterns.track.entity.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Requisito #2 - Iterator: controla um percurso independente pelas faixas.
 */
public class PlaylistIterator implements Iterator<Track> {

  private final List<Track> tracksCopy = new ArrayList<>();
  private int iterationCount = -1;

  /**
   * Inicia o percurso sobre uma cópia da sequência recebida.
   */
  public PlaylistIterator(List<Track> tracks) {
    this.tracksCopy.addAll(tracks);
  }

  @Override
  public boolean hasNext() {
    try {
      tracksCopy.get(this.iterationCount + 1);
      return true;
    } catch (IndexOutOfBoundsException e) {
      return false;
    }
  }

  @Override
  public Track next() {
    if (!hasNext()) {
      throw new NoSuchElementException("Não há mais faixas.");
    }

    this.iterationCount += 1;
    return tracksCopy.get(this.iterationCount);
  }
}
