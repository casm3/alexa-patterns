package br.upe.alexapatterns.playback.state;

import br.upe.alexapatterns.playback.entity.PlaybackStatus;
import br.upe.alexapatterns.track.entity.Track;
import java.util.List;

/**
 * Representa o tocador reproduzindo uma musica.
 */
public class PlayingState implements PlaybackState {

  @Override
  public PlaybackStatus getStatus() {
    return PlaybackStatus.PLAYING;
  }

  @Override
  public void play(MusicPlayer player, List<Track> tracks) {
    player.beginPlaylist(tracks);
  }

  @Override
  public void pause(MusicPlayer player) {
    player.changeState(new PausedState());
  }

  @Override
  public void next(MusicPlayer player) {
    if (!player.advance()) {
      stop(player);
    }
  }

  @Override
  public void stop(MusicPlayer player) {
    player.clearPlaylist();
    player.changeState(new StoppedState());
  }
}