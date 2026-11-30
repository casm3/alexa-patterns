package br.upe.alexapatterns.assistant.command;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Guarda os comandos que ainda precisam ser executados.
 */
public class CommandQueue {

  private final Queue<PlaybackCommand> commands = new ArrayDeque<>();

  /**
   * Adiciona um comando na fila.
   */
  public void enqueue(PlaybackCommand command) {
    commands.add(command);
  }

  /**
   * Executa o proximo comando da fila.
   */
  public boolean executeNext() {
    if (commands.isEmpty()) {
      return false;
    }

    PlaybackCommand comando = commands.poll();
    comando.execute();
    return true;
  }

  /**
   * Executa todos os comandos pendentes.
   */
  public int executeAll() {
    int quantidade = 0;

    while (!commands.isEmpty()) {
      executeNext();
      quantidade++;
    }

    return quantidade;
  }

  /**
   * Retorna a quantidade de comandos pendentes.
   */
  public int size() {
    return commands.size();
  }

  /**
   * Limpa a fila de comandos.
   */
  public void clear() {
    commands.clear();
  }
}