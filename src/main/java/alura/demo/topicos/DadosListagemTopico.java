package alura.demo.topicos;

import java.time.LocalDateTime;

public record DadosListagemTopico(String titulo, String mensagem, String autor, Cursos curso, LocalDateTime dataCriacao, EstadoTopico estado) {

    public DadosListagemTopico(Topico topico) {
        this(topico.getTitulo(), topico.getMensagem(), topico.getAutor(), topico.getCurso(), topico.getDataCriacao(), topico.getEstado());
    }
}
