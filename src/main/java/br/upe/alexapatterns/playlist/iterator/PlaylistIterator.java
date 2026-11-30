package br.upe.alexapatterns.playlist.iterator;

import br.upe.alexapatterns.track.entity.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Percorre as musicas da playlist.
 */
public class PlaylistIterator implements Iterator<Track> {

  private final List<Track> tracks;
  private int posicao;

  /**
   * Cria uma copia da lista de musicas.
   */
  public PlaylistIterator(List<Track> tracks) {
    this.tracks = new ArrayList<>(tracks);
    this.posicao = 0;
  }

  @Override
  public boolean hasNext() {
    return posicao < tracks.size();
  }

  @Override
  public Track next() {
    if (!hasNext()) {
      throw new NoSuchElementException();
    }

    Track musica = tracks.get(posicao);
    posicao++;
    return musica;
  }
}