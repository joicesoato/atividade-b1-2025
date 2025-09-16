package atividade;

import java.time.LocalDate;
import atividade.Midia;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class Livro extends Midia {
    private String autor;
    private String editora;
    private int numeroPaginas;

    @Override
    public String getInformacoes() {
        String mensagem = "Título: " + this.getTitulo();
        String mensagem += "Autor: " + this.getAutor();

        return mensagem;
    }
}