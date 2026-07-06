package ufrn.edu.demo.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record LivroRequestDTO(

        @NotBlank(message = "O título do livro não pode ser nulo ou vazio")
        String titulo,

        @NotBlank(message = "O ISBN do livro não pode ser nulo ou vazio")
        @Pattern(
                regexp = "^(97(8|9))?\\d{9}(\\d|X)$",
                message = "ISBN inválido"
        )
        String isbn,

        @NotNull(message = "O ano de publicação é obrigatório")
        @Min(value = 1000, message = "Ano inválido")
        Integer anoPublicacao,

        @NotNull(message = "A editora é obrigatória")
        Long editoraId,

        @NotBlank(message = "O resumo é obrigatório")
        String resumoTexto

) {
}