# Sistema de Gestão de Biblioteca Distrital do Ile

Sistema em consola desenvolvido em **Java**, para a disciplina de *Introdução a Algoritmos e Programação* (UnISCED), que permite à Biblioteca Distrital gerir o seu inventário de livros e o histórico de empréstimos aos utilizadores.

## Funcionalidades

- **Registo de Livros** — inserção de novos títulos no catálogo (ID único, título, autor, ano, quantidade)
- **Consulta de Catálogo** — listagem completa ou pesquisa por título/autor
- **Gestão de Empréstimos** — empréstimo, devolução e listagem de empréstimos ativos
- **Estatísticas** — livro mais emprestado e total de livros requisitados
- **Registo de Utilizadores** — cadastro dos leitores da biblioteca

## Estrutura do projeto

```
biblioteca/
├── src/
│   ├── Main.java          # Menu interativo (ponto de entrada)
│   ├── Biblioteca.java     # Lógica central (arrays/matrizes como BD em memória)
│   ├── Livro.java          # Modelo de dados: Livro
│   ├── Utilizador.java     # Modelo de dados: Utilizador
│   └── Emprestimo.java     # Modelo de dados: Emprestimo
└── README.md
```

## Estruturas de dados utilizadas

- **Arrays (vetores)**: `Livro[]`, `Utilizador[]` e `Emprestimo[]` simulam tabelas de uma base de dados em memória.
- **Matriz**: `int[][]` (livro × utilizador) em `Biblioteca.gerarMatrizEmprestimos()`, que regista quantas vezes cada utilizador requisitou cada livro.

## Dependências

- **JDK 17 ou superior** (testado com OpenJDK 21). Não são usadas bibliotecas externas.

## Como configurar e executar

### 1. Instalar o JDK
Descarregar em: https://adoptium.net/ (escolher a versão 17 ou 21 LTS)

Verificar a instalação:
```bash
java -version
javac -version
```

### 2. Clonar o repositório
```bash
git clone <link-do-repositorio>
cd biblioteca
```

### 3. Compilar
```bash
cd src
javac *.java
```

### 4. Executar
```bash
java Main
```

### Alternativa: usando uma IDE
Basta abrir a pasta do projeto no **IntelliJ IDEA**, **Eclipse** ou **VS Code** (com a extensão Java) e correr a classe `Main.java` diretamente.

## Dados de exemplo

Ao iniciar, o sistema carrega automaticamente 3 livros e 2 utilizadores de exemplo, para facilitar os testes imediatos das funcionalidades de empréstimo/devolução.

## Autor

Gildo Domingos Leandro – 71260088 — Licenciatura em Engenharia Informática — UnISCED
