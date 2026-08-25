/**
 * Classe Livro
 * Representa uma obra do catálogo da Biblioteca Municipal.
 */
public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private int quantidadeTotal;
    private int quantidadeDisponivel;
    private int vezesEmprestado; // usado para as estatísticas

    public Livro(int id, String titulo, String autor, int anoPublicacao, int quantidadeTotal) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeTotal;
        this.vezesEmprestado = 0;
    }

    // ---------- Getters ----------
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public int getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public int getVezesEmprestado() {
        return vezesEmprestado;
    }

    // ---------- Operações de negócio ----------

    /**
     * Verifica se existe pelo menos um exemplar disponível para empréstimo.
     */
    public boolean temExemplarDisponivel() {
        return quantidadeDisponivel > 0;
    }

    /**
     * Regista o empréstimo de um exemplar (diminui a quantidade disponível
     * e incrementa o contador de vezes emprestado).
     */
    public void registarEmprestimo() {
        if (temExemplarDisponivel()) {
            quantidadeDisponivel--;
            vezesEmprestado++;
        }
    }

    /**
     * Regista a devolução de um exemplar (aumenta a quantidade disponível
     * sem ultrapassar o total).
     */
    public void registarDevolucao() {
        if (quantidadeDisponivel < quantidadeTotal) {
            quantidadeDisponivel++;
        }
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %-4d | Título: %-30s | Autor: %-20s | Ano: %-6d | Disponíveis: %d/%d",
            id, titulo, autor, anoPublicacao, quantidadeDisponivel, quantidadeTotal
        );
    }
}
