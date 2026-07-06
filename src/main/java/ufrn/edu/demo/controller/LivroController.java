package ufrn.edu.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ufrn.edu.demo.dto.request.LivroRequestDTO;
import ufrn.edu.demo.dto.response.LivroResponseDTO;
import ufrn.edu.demo.entity.Livro;
import ufrn.edu.demo.service.LivroService;

import java.net.URI;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @GetMapping
    public ResponseEntity<Page<LivroResponseDTO>> listar(Pageable pageable) {
        Page<LivroResponseDTO> livros = livroService.listar(pageable)
                .map(LivroResponseDTO::from);

        return ResponseEntity.ok(livros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> buscarPorId(@PathVariable Long id) {
        Livro livro = livroService.buscarPorId(id);
        return ResponseEntity.ok(LivroResponseDTO.from(livro));
    }

    @PostMapping
    public ResponseEntity<LivroResponseDTO> criar(@RequestBody @Valid LivroRequestDTO dto) {
        Livro livro = livroService.criar(dto);

        return ResponseEntity
                .created(URI.create("/livros/" + livro.getId()))
                .body(LivroResponseDTO.from(livro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid LivroRequestDTO dto
    ) {
        Livro livro = livroService.atualizar(id, dto);
        return ResponseEntity.ok(LivroResponseDTO.from(livro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        livroService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{livroId}/autores/{autorId}")
    public ResponseEntity<LivroResponseDTO> adicionarAutor(
            @PathVariable Long livroId,
            @PathVariable Long autorId
    ) {
        Livro livro = livroService.adicionarAutor(livroId, autorId);
        return ResponseEntity.ok(LivroResponseDTO.from(livro));
    }
}