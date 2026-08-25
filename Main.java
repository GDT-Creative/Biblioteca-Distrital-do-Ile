import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe Main
 * Ponto de entrada do sistema. Disponibiliza um menu interativo de consola
 * para o bibliotecário gerir livros, utilizadores e empréstimos.
 */
public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        carregarDadosDeExemplo(); // dados iniciais para facilitar os testes
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> registarLivro();
                case 2 -> consultarCatalogo();
                case 3 -> gerirEmprestimos();
                case 4 -> exibirEstatisticas();
                case 5 -> registarUtilizador();
                case 0 -> System.out.println("\nA encerrar o sistema. Até breve!");
                default -> System.out.println("\n[Erro] Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    // =========================================================
    // MENU PRINCIPAL
    // =========================================================

    private static void exibirMenu() {
        System.out.println("\n==========================================");
        System.out.println("   SISTEMA DE GESTÃO - BIBLIOTECA DISTRITAL DO ILE");
        System.out.println("==========================================");
        System.out.println("1. Registar novo livro");
        System.out.println("2. Consultar catálogo");
        System.out.println("3. Gestão de empréstimos");
        System.out.println("4. Estatísticas");
        System.out.println("5. Registar novo utilizador");
        System.out.println("0. Sair");
        System.out.println("==========================================");
    }

    // =========================================================
    // 1. REGISTO DE LIVROS
    // =========================================================

    private static void registarLivro() {
        System.out.println("\n--- Registo de Novo Livro ---");
        try {
            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            System.out.print("Autor: ");
            String autor = scanner.nextLine();

            int ano = lerInteiro("Ano de publicação: ");
            int quantidade = lerInteiro("Quantidade disponível: ");

            if (quantidade < 0 || ano < 0) {
                System.out.println("[Erro] Ano e quantidade devem ser valores positivos.");
                return;
            }

            Livro livro = biblioteca.registarLivro(titulo, autor, ano, quantidade);
            System.out.println("Livro registado com sucesso! ID atribuído: " + livro.getId());

        } catch (IllegalStateException e) {
            System.out.println("[Erro] " + e.getMessage());
        }
    }

    // =========================================================
    // 5. REGISTO DE UTILIZADORES
    // =========================================================

    private static void registarUtilizador() {
        System.out.println("\n--- Registo de Novo Utilizador ---");
        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Contacto (telefone/email): ");
            String contacto = scanner.nextLine();

            Utilizador u = biblioteca.registarUtilizador(nome, contacto);
            System.out.println("Utilizador registado com sucesso! ID atribuído: " + u.getId());

        } catch (IllegalStateException e) {
            System.out.println("[Erro] " + e.getMessage());
        }
    }

    // =========================================================
    // 2. CONSULTA DE CATÁLOGO
    // =========================================================

    private static void consultarCatalogo() {
        System.out.println("\n--- Consulta de Catálogo ---");
        System.out.println("1. Listar todos os livros");
        System.out.println("2. Pesquisar por título ou autor");
        int opcao = lerInteiro("Escolha: ");

        if (opcao == 1) {
            Livro[] livros = biblioteca.listarTodosOsLivros();
            imprimirLivros(livros);

        } else if (opcao == 2) {
            System.out.print("Termo de pesquisa: ");
            String termo = scanner.nextLine();
            Livro[] resultado = biblioteca.pesquisarPorTituloOuAutor(termo);
            imprimirLivros(resultado);

        } else {
            System.out.println("[Erro] Opção inválida.");
        }
    }

    private static void imprimirLivros(Livro[] livros) {
        if (livros.length == 0) {
            System.out.println("Nenhum livro encontrado.");
            return;
        }
        System.out.println("\nTotal encontrado: " + livros.length);
        for (Livro l : livros) {
            System.out.println(l);
        }
    }

    // =========================================================
    // 3. GESTÃO DE EMPRÉSTIMOS
    // =========================================================

    private static void gerirEmprestimos() {
        System.out.println("\n--- Gestão de Empréstimos ---");
        System.out.println("1. Fazer empréstimo");
        System.out.println("2. Registar devolução");
        System.out.println("3. Listar empréstimos activos");
        int opcao = lerInteiro("Escolha: ");

        switch (opcao) {
            case 1 -> fazerEmprestimo();
            case 2 -> registarDevolucao();
            case 3 -> listarEmprestimosAtivos();
            default -> System.out.println("[Erro] Opção inválida.");
        }
    }

    private static void fazerEmprestimo() {
        try {
            int idLivro = lerInteiro("ID do livro: ");
            int idUtilizador = lerInteiro("ID do utilizador: ");

            biblioteca.efetuarEmprestimo(idLivro, idUtilizador);
            System.out.println("Empréstimo feito com sucesso!");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("[Erro] " + e.getMessage());
        }
    }

    private static void registarDevolucao() {
        int idLivro = lerInteiro("ID do livro: ");
        int idUtilizador = lerInteiro("ID do utilizador: ");

        boolean sucesso = biblioteca.registarDevolucao(idLivro, idUtilizador);
        if (sucesso) {
            System.out.println("Devolução registada com sucesso!");
        } else {
            System.out.println("[Erro] Não foi encontrado um empréstimo activo para esse livro/utilizador.");
        }
    }

    private static void listarEmprestimosAtivos() {
        Emprestimo[] activos = biblioteca.listarEmprestimosAtivos();
        if (activos.length == 0) {
            System.out.println("Não existem empréstimos activos no momento.");
            return;
        }
        System.out.println("\nEmpréstimos activos:");
        for (Emprestimo e : activos) {
            System.out.println(e);
        }
    }

    // =========================================================
    // 4. ESTATÍSTICAS
    // =========================================================

    private static void exibirEstatisticas() {
        System.out.println("\n--- Estatísticas ---");

        Livro maisEmprestado = biblioteca.livroMaisEmprestado();
        if (maisEmprestado == null || maisEmprestado.getVezesEmprestado() == 0) {
            System.out.println("Ainda não foram registados empréstimos.");
        } else {
            System.out.println("Livro mais emprestado: \"" + maisEmprestado.getTitulo()
                    + "\" (" + maisEmprestado.getVezesEmprestado() + " empréstimos)");
        }

        System.out.println("Número total de livros requisitados: " + biblioteca.totalDeLivrosRequisitados());
    }

    // =========================================================
    // DADOS DE EXEMPLO (facilita testes/demonstração)
    // =========================================================

    private static void carregarDadosDeExemplo() {
        biblioteca.registarLivro("Karingana Ua Karingana", "José Craveirinha", 1963, 3);
        biblioteca.registarLivro("Nós Matámos o Cão-Tinhoso", "Luís Bernardo Honwana", 1964, 2);
        biblioteca.registarLivro("Niketche: Uma História de Poligamia", "Paulina Chiziane", 2001, 4);

        biblioteca.registarUtilizador("Ana Sitoe", "84xxxxxxx");
        biblioteca.registarUtilizador("Gildo Domingos Leandro", "85xxxxxxx");
    }

    // =========================================================
    // UTILITÁRIO - leitura segura de inteiros
    // =========================================================

    private static int lerInteiro(String mensagem) {
        int valor;
        while (true) {
            try {
                System.out.print(mensagem);
                valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("[Erro] Por favor, insira um número válido.");
            }
        }
    }
}
