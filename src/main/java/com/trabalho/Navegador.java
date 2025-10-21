package com.trabalho;

public class Navegador {

  private String paginaAtual;

  public void visitar(String url) {
    this.paginaAtual = url;
    System.out.println("Navegador para: " + this.paginaAtual);
  }

  public PaginaMemento salvarEstado() {
    System.out.println("Estado salvo: " + this.paginaAtual);
    return new PaginaMemento(this.paginaAtual);
  }

  public void restaurarEstado(PaginaMemento memento) {
    this.paginaAtual = memento.getUrl();
    System.out.println("Restaurado para: " + this.paginaAtual);
  }

  public String getPaginaAtual() {
    return paginaAtual;
  }
}
