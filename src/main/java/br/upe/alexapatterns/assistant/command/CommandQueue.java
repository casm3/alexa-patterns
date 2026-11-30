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
    commands.add(command);
  }

  /**
   * Remove e executa o próximo comando; devolve false se a fila estiver vazia.
   */
  public boolean executeNext() {
    if (!commands.isEmpty()) {
      commands.remove().execute();
      return true;
    } else {
      return false;
    }
  }

  /**
   * Executa os pedidos em ordem e devolve a quantidade concluída, ou propaga o erro.
   */
  public int executeAll() {
    int counter = 0;
    while (this.executeNext()) {
      counter++;
    }
    return counter;
  }

  /**
   * Informa quantos comandos ainda estão pendentes.
   */
  public int size() {
    return commands.size();
  }

  /**
   * Descarta os comandos pendentes, sem alterar o tocador.
   */
  public void clear() {
    commands.clear();
  }
}
