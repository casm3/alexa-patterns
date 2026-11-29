package br.upe.alexapatterns.playlist.iterator;

import br.upe.alexapatterns.track.entity.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** Percorre uma cópia das faixas da playlist. */
public class PlaylistIterator implements Iterator<Track> {

  private final List<Track> tracks;
  private int position;

  /**
   * Cria o iterador com uma cópia das faixas.
   *
   * @param tracks faixas a percorrer
   */
  public PlaylistIterator(List<Track> tracks) {
    this.tracks = new ArrayList<>(tracks);
  }

  @Override
  public boolean hasNext() {
    return position < tracks.size();
  }

  @Override
  public Track next() {
    if (!hasNext()) {
      throw new NoSuchElementException();
    }
    return tracks.get(position++);
  }

  @Override
  public void remove() {
    throw new UnsupportedOperationException();
  }
}