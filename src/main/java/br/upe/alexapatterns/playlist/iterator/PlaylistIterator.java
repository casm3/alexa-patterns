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

  private final List<Track> listaCopia;
  private int contador;

  /**
   * Inicia o percurso sobre uma cópia da sequência recebida.
   */
  public PlaylistIterator(List<Track> tracks) {
    this.listaCopia = new ArrayList<>(tracks);
    this.contador = 0;
  }

  @Override
  public boolean hasNext() {
    return contador < listaCopia.size();
  }

  @Override
  public Track next() {
    if (!hasNext()) {
      throw new NoSuchElementException("Não há mais faixas na playlist");
    }
    Track track = listaCopia.get(contador);
    contador++;
    return track;
  }
}
