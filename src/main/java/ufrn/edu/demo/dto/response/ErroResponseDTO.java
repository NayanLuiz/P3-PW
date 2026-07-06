package ufrn.edu.demo.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record ErroResponseDTO(
        LocalDateTime dataHora,
        int status,
        String erro,
        List<String> mensagens
) {
}