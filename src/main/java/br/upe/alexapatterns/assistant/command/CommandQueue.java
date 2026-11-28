package br.upe.alexapatterns.assistant.command;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Requisito #5 - Command: armazena pedidos para execução posterior em ordem de inclusão.
 */
public class CommandQueue {

  private final Queue<PlaybackCommand> commands = new ArrayDeque<>();

  /**
   * Registra um comando não nulo, sem executá-lo.
   */
  public void enqueue(PlaybackCommand command) {
    if (command == null) {
      throw new NullPointerException("Comando nulo.");
    }

    this.commands.add(command);
  }

  /**
   * Remove e executa o próximo comando; devolve false se a fila estiver vazia.
   */
  public boolean executeNext() {
    if (this.commands.isEmpty()) {
      return false;
    }

    PlaybackCommand command = this.commands.remove();
    command.execute();
    return true;
  }

  /**
   * Executa os pedidos em ordem e devolve a quantidade concluída, ou propaga o erro.
   */
  public int executeAll() {
    int count = 0;
    for (PlaybackCommand c : this.commands) {
      this.commands.remove(c);
      c.execute();
      count++;
    }
    return count;
  }

  /**
   * Informa quantos comandos ainda estão pendentes.
   */
  public int size() {
    return this.commands.size();
  }

  /**
   * Descarta os comandos pendentes, sem alterar o tocador.
   */
  public void clear() {
    this.commands.clear();
  }
}
