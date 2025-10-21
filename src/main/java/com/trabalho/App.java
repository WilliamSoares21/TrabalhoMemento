package com.trabalho;

public class App {
  public static void main(String[] args) {
    Navegador navegador = new Navegador();
    Historico historico = new Historico();

    System.out.println("--- Iniciando navegação ---");

    navegador.visitar("google.com");
    historico.salvar(navegador);

    navegador.visitar("github.com");
    historico.salvar(navegador);

    navegador.visitar("stackoverflow.com");

    System.out.println("\nPágina atual: " + navegador.getPaginaAtual());
    System.out.println("\n--- usando o historico ---");

    historico.voltar(navegador);
    System.out.println("Página atual após voltar: " + navegador.getPaginaAtual());

    historico.voltar(navegador);

    System.out.println("\n--- Usando o Avançar ---");

    historico.avancar(navegador);
    System.out.println("Página atual após avançar: " + navegador.getPaginaAtual());

    System.out.println("\n--- Visitando um nova página ---");
    navegador.visitar("reddit.com");
    historico.salvar(navegador);

    historico.avancar(navegador);
    System.out.println("Página atual após tentar avançar: " + navegador.getPaginaAtual());

  }
}
