package br.upe.alexapatterns.playlist.iterator;

import br.upe.alexapatterns.track.entity.Track;
import java.util.Iterator;
import java.util.List;

/**
 * Requisito #2 - Iterator: controla um percurso independente pelas faixas.
 */
public class PlaylistIterator implements Iterator<Track> {

  private final List<Track> tracks;
  private int index = 0;

  /**
   * Inicia o percurso sobre uma cópia da sequência recebida.
   */
  public PlaylistIterator(List<Track> tracks) {
    this.tracks = List.copyOf(tracks);
  }

  @Override
  public boolean hasNext() {
    return index < tracks.size();
  }

  @Override
  public Track next() {
    if (!hasNext()) {
      throw new java.util.NoSuchElementException();
    }
    return tracks.get(index++);
  }
}
