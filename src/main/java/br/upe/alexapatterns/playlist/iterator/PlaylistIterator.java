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

  private int nextTrack = 0;
  private List<Track> currentTrackList;

  /**
   * Inicia o percurso sobre uma cópia da sequência recebida.
   */
  public PlaylistIterator(List<Track> tracks) {
    this.currentTrackList = new ArrayList<>(tracks);
  }

  @Override
  public boolean hasNext() {
    return this.nextTrack <= (this.currentTrackList.size() - 1);
  }

  @Override
  public Track next() {
    if (this.hasNext()) {
      Track track = this.currentTrackList.get(this.nextTrack);
      this.nextTrack = this.nextTrack + 1;
      return track;
    } else {
      throw new NoSuchElementException("Não há um proximo elemento na lista");
    }
  }
}
