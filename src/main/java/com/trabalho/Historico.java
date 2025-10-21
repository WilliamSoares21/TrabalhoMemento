package com.trabalho;

import java.util.Stack;

public class Historico {

  private final Stack<PaginaMemento> historicoVoltar = new Stack<>();

  private final Stack<PaginaMemento> historicoAvancar = new Stack<>();

  public void salvar(Navegador navegador) {
    historicoAvancar.clear();
    historicoVoltar.push(navegador.salvarEstado());
  }

  public void voltar(Navegador navegador) {
    if (!historicoVoltar.isEmpty()) {
      historicoAvancar.push(navegador.salvarEstado());

      PaginaMemento estadoAnterior = historicoVoltar.pop();
      navegador.restaurarEstado(estadoAnterior);
    } else {
      System.out.println("Não há páginas para voltar.");
    }
  }

  public void avancar(Navegador navegador) {
    if (!historicoAvancar.isEmpty()) {
      historicoVoltar.push(navegador.salvarEstado());

      PaginaMemento estadoSeguinte = historicoAvancar.pop();
      navegador.restaurarEstado(estadoSeguinte);
    } else {
      System.out.println("Não há páginas para avançar.");
    }
  }
}
