/**
 * Classe Biblioteca
 * Núcleo do sistema: gere o catálogo de livros, os utilizadores e os
 * empréstimos, usando arrays (vetores) como base de dados simulada em memória.
 */
public class Biblioteca {

    private static final int CAPACIDADE_MAXIMA = 100;

    private Livro[] livros;
    private int totalLivros;

    private Utilizador[] utilizadores;
    private int totalUtilizadores;

    private Emprestimo[] emprestimos;
    private int totalEmprestimos;

    private int proximoIdLivro;
    private int proximoIdUtilizador;

    public Biblioteca() {
        livros = new Livro[CAPACIDADE_MAXIMA];
        utilizadores = new Utilizador[CAPACIDADE_MAXIMA];
        emprestimos = new Emprestimo[CAPACIDADE_MAXIMA];
        totalLivros = 0;
        totalUtilizadores = 0;
        totalEmprestimos = 0;
        proximoIdLivro = 1;
        proximoIdUtilizador = 1;
    }

    // =========================================================
    // REGISTO DE LIVROS
    // =========================================================

    public Livro registarLivro(String titulo, String autor, int ano, int quantidade) {
        if (totalLivros >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("Catálogo cheio. Não é possível registar mais livros.");
        }
        Livro novo = new Livro(proximoIdLivro, titulo, autor, ano, quantidade);
        livros[totalLivros] = novo;
        totalLivros++;
        proximoIdLivro++;
        return novo;
    }

    // =========================================================
    // REGISTO DE UTILIZADORES
    // =========================================================

    public Utilizador registarUtilizador(String nome, String contacto) {
        if (totalUtilizadores >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("Limite de utilizadores atingido.");
        }
        Utilizador novo = new Utilizador(proximoIdUtilizador, nome, contacto);
        utilizadores[totalUtilizadores] = novo;
        totalUtilizadores++;
        proximoIdUtilizador++;
        return novo;
    }

    // =========================================================
    // CONSULTA DE CATÁLOGO
    // =========================================================

    public Livro[] listarTodosOsLivros() {
        Livro[] copia = new Livro[totalLivros];
        for (int i = 0; i < totalLivros; i++) {
            copia[i] = livros[i];
        }
        return copia;
    }

    /**
     * Pesquisa livros cujo título ou autor contenham o termo indicado
     * (pesquisa parcial, sem distinção entre maiúsculas/minúsculas).
     */
    public Livro[] pesquisarPorTituloOuAutor(String termo) {
        String termoLower = termo.toLowerCase();
        Livro[] temp = new Livro[totalLivros];
        int count = 0;

        for (int i = 0; i < totalLivros; i++) {
            Livro l = livros[i];
            if (l.getTitulo().toLowerCase().contains(termoLower)
                    || l.getAutor().toLowerCase().contains(termoLower)) {
                temp[count] = l;
                count++;
            }
        }

        Livro[] resultado = new Livro[count];
        for (int i = 0; i < count; i++) {
            resultado[i] = temp[i];
        }
        return resultado;
    }

    public Livro buscarLivroPorId(int id) {
        for (int i = 0; i < totalLivros; i++) {
            if (livros[i].getId() == id) {
                return livros[i];
            }
        }
        return null;
    }

    public Utilizador buscarUtilizadorPorId(int id) {
        for (int i = 0; i < totalUtilizadores; i++) {
            if (utilizadores[i].getId() == id) {
                return utilizadores[i];
            }
        }
        return null;
    }

    public Utilizador[] listarTodosOsUtilizadores() {
        Utilizador[] copia = new Utilizador[totalUtilizadores];
        for (int i = 0; i < totalUtilizadores; i++) {
            copia[i] = utilizadores[i];
        }
        return copia;
    }

    // =========================================================
    // GESTÃO DE EMPRÉSTIMOS
    // =========================================================

    /**
     * Efectua o empréstimo de um livro a um utilizador registado.
     * Lança exceção se o livro/utilizador não existir ou não houver exemplares.
     */
    public Emprestimo fazerEmprestimo(int idLivro, int idUtilizador) {
        Livro livro = buscarLivroPorId(idLivro);
        if (livro == null) {
            throw new IllegalArgumentException("Livro com ID " + idLivro + " não encontrado.");
        }

        Utilizador utilizador = buscarUtilizadorPorId(idUtilizador);
        if (utilizador == null) {
            throw new IllegalArgumentException("Utilizador com ID " + idUtilizador + " não encontrado.");
        }

        if (!livro.temExemplarDisponivel()) {
            throw new IllegalStateException("Não há exemplares disponíveis de \"" + livro.getTitulo() + "\".");
        }

        if (totalEmprestimos >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("Limite de registos de empréstimo atingido.");
        }

        livro.registarEmprestimo();
        Emprestimo novo = new Emprestimo(idLivro, idUtilizador);
        emprestimos[totalEmprestimos] = novo;
        totalEmprestimos++;

        return novo;
    }

    /**
     * Regista a devolução do empréstimo ativo mais antigo para o par
     * livro/utilizador indicado.
     */
    public boolean registarDevolucao(int idLivro, int idUtilizador) {
        for (int i = 0; i < totalEmprestimos; i++) {
            Emprestimo e = emprestimos[i];
            if (e.getIdLivro() == idLivro && e.getIdUtilizador() == idUtilizador && !e.isDevolvido()) {
                e.marcarComoDevolvido();
                Livro livro = buscarLivroPorId(idLivro);
                if (livro != null) {
                    livro.registarDevolucao();
                }
                return true;
            }
        }
        return false;
    }

    public Emprestimo[] listarEmprestimosAtivos() {
        Emprestimo[] temp = new Emprestimo[totalEmprestimos];
        int count = 0;
        for (int i = 0; i < totalEmprestimos; i++) {
            if (!emprestimos[i].isDevolvido()) {
                temp[count] = emprestimos[i];
                count++;
            }
        }
        Emprestimo[] resultado = new Emprestimo[count];
        for (int i = 0; i < count; i++) {
            resultado[i] = temp[i];
        }
        return resultado;
    }

    // =========================================================
    // ESTATÍSTICAS
    // =========================================================

    public Livro livroMaisEmprestado() {
        if (totalLivros == 0) {
            return null;
        }
        Livro maisEmprestado = livros[0];
        for (int i = 1; i < totalLivros; i++) {
            if (livros[i].getVezesEmprestado() > maisEmprestado.getVezesEmprestado()) {
                maisEmprestado = livros[i];
            }
        }
        return maisEmprestado;
    }

    public int totalDeLivrosRequisitados() {
        int total = 0;
        for (int i = 0; i < totalEmprestimos; i++) {
            total++;
        }
        return total;
    }

    /**
     * Matriz simples (livro x utilizador) que regista quantas vezes
     * cada utilizador pediu emprestado cada livro.
     * Demonstra o uso de matrizes exigido no enunciado.
     */
    public int[][] gerarMatrizEmprestimos() {
        int[][] matriz = new int[totalLivros][totalUtilizadores];

        for (int i = 0; i < totalEmprestimos; i++) {
            Emprestimo e = emprestimos[i];
            int indiceLivro = indiceDoLivro(e.getIdLivro());
            int indiceUtilizador = indiceDoUtilizador(e.getIdUtilizador());
            if (indiceLivro != -1 && indiceUtilizador != -1) {
                matriz[indiceLivro][indiceUtilizador]++;
            }
        }
        return matriz;
    }

    private int indiceDoLivro(int idLivro) {
        for (int i = 0; i < totalLivros; i++) {
            if (livros[i].getId() == idLivro) {
                return i;
            }
        }
        return -1;
    }

    private int indiceDoUtilizador(int idUtilizador) {
        for (int i = 0; i < totalUtilizadores; i++) {
            if (utilizadores[i].getId() == idUtilizador) {
                return i;
            }
        }
        return -1;
    }

    public int getTotalLivros() {
        return totalLivros;
    }

    public int getTotalUtilizadores() {
        return totalUtilizadores;
    }
}
