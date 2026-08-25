/**
 * Classe Emprestimo
 * Representa o registo de um empréstimo de um livro a um utilizador,
 * incluindo o respectivo estado (activo/devolvido).
 */
public class Emprestimo {

    private int idLivro;
    private int idUtilizador;
    private boolean devolvido;

    public Emprestimo(int idLivro, int idUtilizador) {
        this.idLivro = idLivro;
        this.idUtilizador = idUtilizador;
        this.devolvido = false;
    }

    public int getIdLivro() {
        return idLivro;
    }

    public int getIdUtilizador() {
        return idUtilizador;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public void marcarComoDevolvido() {
        this.devolvido = true;
    }

    @Override
    public String toString() {
        String estado = devolvido ? "Devolvido" : "Em curso";
        return String.format(
            "Livro ID: %-4d | Utilizador ID: %-4d | Estado: %s",
            idLivro, idUtilizador, estado
        );
    }
}
