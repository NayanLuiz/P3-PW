package ufrn.edu.demo.dto.response;

import ufrn.edu.demo.entity.Livro;

import java.util.List;

public record LivroResponseDTO(
        Long id,
        String titulo,
        String isbn,
        Integer anoPublicacao,
        String editora,
        String resumo,
        List<String> autores
) {
    public static LivroResponseDTO from(Livro livro) {
        return new LivroResponseDTO(
                livro.getId(),
                livro.getTitulo(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.getEditora().getNome(),
                livro.getResumo() != null ? livro.getResumo().getTexto() : null,
                livro.getAutores()
                        .stream()
                        .map(autor -> autor.getNome())
                        .toList()
        );
    }
}