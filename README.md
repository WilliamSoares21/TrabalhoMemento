# Navegador com Histórico (Padrão Memento)

Projeto acadêmico simples para demonstrar a aplicação prática do padrão de projeto (Design Pattern) Memento. O sistema simula um navegador web com funcionalidades de histórico para "voltar" e "avançar" páginas.

## 📋 Índice

- [🎯 Objetivo do Projeto](#-objetivo-do-projeto)
- [✨ O Padrão Memento](#-o-padrão-memento)
- [🛠️ Requisitos](#️-requisitos)
- [🚀 Como Executar](#-como-executar)
- [📁 Estrutura do Projeto](#-estrutura-do-projeto)
- [📐 Diagrama UML](#-diagrama-uml)
- [📄 Exemplo de Saída](#-exemplo-de-saída)
- [👥 Equipe](#-equipe)
- [📄 Licença](#-licença)

## 🎯 Objetivo do Projeto

O objetivo deste trabalho é desenvolver um sistema simples em Java que aplique o padrão de projeto Memento. O foco é na compreensão prática do padrão, aplicando-o em um cenário real e didático: o gerenciamento do histórico de páginas visitadas em um navegador.

Este projeto cumpre os seguintes requisitos:

- Aplicação do padrão de projeto Memento
- Código comentado explicando a implementação do padrão
- Demonstração funcional via console
- Diagrama UML simplificado para representar a arquitetura

## ✨ O Padrão Memento

O padrão Memento permite salvar e restaurar o estado anterior de um objeto sem revelar os detalhes de sua implementação. Ele é ideal para funcionalidades como "desfazer" (undo) ou, neste caso, histórico de navegação.

Ele é composto por três partes principais:

### Originator (Originador)

É o objeto cujo estado queremos salvar.

- **No nosso projeto**: A classe `Navegador`, que guarda a `paginaAtual`.

### Memento (Lembrete)

É um objeto que armazena o estado do Originator. Ele protege seu conteúdo e apenas o Originator que o criou pode acessá-lo.

- **No nosso projeto**: A classe `PaginaMemento`, que armazena a URL de uma página.

### Caretaker (Zelador)

É o objeto que guarda os Mementos. Ele é responsável por quando salvar e quando restaurar o estado, mas nunca inspeciona ou modifica o conteúdo de um Memento.

- **No nosso projeto**: A classe `Historico`, que gerencia as pilhas de "voltar" e "avançar".

## 📐 Diagrama UML

Diagrama de classes simplificado que representa a relação entre os componentes do padrão Memento no projeto.

```mermaid
classDiagram
    class Navegador {
        -paginaAtual: String
        +visitar(url: String)
        +salvarEstado(): PaginaMemento
        +restaurarEstado(m: PaginaMemento)
    }

    class PaginaMemento {
        -url: String
        +getUrlSalva(): String
    }

    class Historico {
        -historicoVoltar: Stack~PaginaMemento~
        -historicoAvancar: Stack~PaginaMemento~
        +salvar(nav: Navegador)
        +voltar(nav: Navegador)
        +avancar(nav: Navegador)
    }
    
    class App {
        +main(args: String[])
    }

    Navegador ..> PaginaMemento : cria e usa
    Historico o-- PaginaMemento : guarda
    App --> Navegador
    App --> Historico
```

> **Nota**: Este diagrama pode ser visualizado em ambientes que suportam a sintaxe Mermaid (GitHub, GitLab, etc.).

## 📁 Estrutura do Projeto

O projeto segue a estrutura padrão do Maven:

```
TrabalhoMemento/
├── pom.xml                           # Configuração do Maven
├── README.md                         # Documentação do projeto
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── trabalho/
│                   ├── App.java              # Classe principal
│                   ├── Navegador.java        # (Originator) Objeto cujo estado é salvo
│                   ├── PaginaMemento.java    # (Memento) Armazena o estado (URL)
│                   └── Historico.java        # (Caretaker) Gerencia os Mementos
└── target/                           # Diretório gerado pelo Maven com os arquivos compilados
    ├── classes/                      # Arquivos .class compilados
    └── TrabalhoMemento-1.0-SNAPSHOT.jar  # JAR empacotado
```

### Componentes do Padrão Memento

- **PaginaMemento.java**: (Memento) Armazena o estado da URL visitada
- **Navegador.java**: (Originator) O objeto cujo estado é salvo e restaurado
- **Historico.java**: (Caretaker) Gerencia as pilhas de histórico de navegação
- **App.java**: Classe principal com demonstração de uso do padrão

## 🛠️ Requisitos

- **Java 21** ou superior
- **Maven 3.6+** para gerenciamento de dependências e build

## 🚀 Como Executar

Este projeto utiliza Maven como ferramenta de build e gerenciamento de dependências.

### Opção 1: Usando Maven (Recomendado)

O projeto está configurado com o plugin `exec-maven-plugin` para facilitar a execução:

```bash
# Compilar o projeto
mvn clean compile

# Executar diretamente com Maven
mvn exec:java
```

### Opção 2: Executando o JAR compilado

```bash
# Compilar e empacotar o projeto
mvn clean package

# Executar o JAR gerado (localizado em target/TrabalhoMemento-1.0-SNAPSHOT.jar)
java -cp target/TrabalhoMemento-1.0-SNAPSHOT.jar com.trabalho.App
```

### Opção 3: Compilação manual (sem Maven)

Se preferir compilar manualmente com `javac`:

```bash
# Navegar até o diretório src/main/java
cd src/main/java

# Compilar todos os arquivos .java
javac com/trabalho/*.java

# Executar a classe principal
java com.trabalho.App
```

A saída no console irá demonstrar a navegação entre as páginas e o uso das funções de "voltar" e "avançar".

## 📄 Exemplo de Saída

```
--- Iniciando navegação ---
Navegador para: google.com
Estado salvo: google.com
Navegador para: github.com
Estado salvo: github.com
Navegador para: stackoverflow.com

Página atual: stackoverflow.com

--- usando o historico ---
Estado salvo: stackoverflow.com
Restaurado para: github.com
Página atual após voltar: github.com
Estado salvo: github.com
Restaurado para: google.com

--- Usando o Avançar ---
Estado salvo: google.com
Restaurado para: github.com
Página atual após avançar: github.com
...
```

## 👥 Equipe

**Equipe 8**

- William Soares
- Richardyson Nogueira

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.
