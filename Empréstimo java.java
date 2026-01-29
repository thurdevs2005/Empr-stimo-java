package model;

import java.time.LocalDate;

public class Emprestimo {
    private Livro livro;
    private Cliente cliente;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, Cliente cliente) {
        this.livro = livro;
        this.cliente = cliente;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = dataEmprestimo.plusDays(7);
    }

    public boolean atrasado() {
        return LocalDate.now().isAfter(dataDevolucao);
    }

    public Livro getLivro() {
        return livro;
    }

    @Override
    public String toString() {
        return livro + " | Cliente: " + cliente +
               " | Devolução: " + dataDevolucao;
    }
}
