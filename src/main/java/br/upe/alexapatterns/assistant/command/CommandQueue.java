package br.upe.alexapatterns.assistant.command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Fila de comandos executados na ordem de inclusão. */
public class CommandQueue {

  private final Deque<PlaybackCommand> commands = new ArrayDeque<>();

  /**
   * Enfileira um comando sem executá-lo.
   *
   * @param command comando a enfileirar, não nulo
   */
  public void enqueue(PlaybackCommand command) {
    commands.addLast(Objects.requireNonNull(command));
  }

  /**
   * Remove e executa o próximo comando.
   *
   * @return true se executou, false se a fila estava vazia
   */
  public boolean executeNext() {
    PlaybackCommand command = commands.pollFirst();
    if (command == null) {
      return false;
    }
    command.execute();
    return true;
  }

  /**
   * Executa todos os comandos em ordem.
   *
   * @return quantos comandos foram concluídos
   */
  public int executeAll() {
    int executed = 0;
    while (executeNext()) {
      executed++;
    }
    return executed;
  }

  /**
   * Informa quantos comandos estão pendentes.
   *
   * @return quantidade de pendentes
   */
  public int size() {
    return commands.size();
  }

  /** Descarta os comandos pendentes sem executá-los. */
  public void clear() {
    commands.clear();
  }
}