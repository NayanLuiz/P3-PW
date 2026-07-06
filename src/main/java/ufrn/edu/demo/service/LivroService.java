package ufrn.edu.demo.service;

import ufrn.edu.demo.dto.request.LivroRequestDTO;
import ufrn.edu.demo.entity.*;
import ufrn.edu.demo.repository.*;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
    private final EditoraRepository editoraRepository;
    private final AutorRepository autorRepository;

    public Page<Livro> listar(Pageable pageable) {
        return livroRepository.findAll(pageable);
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));
    }

    public Livro criar(LivroRequestDTO dto) {
        Editora editora = editoraRepository.findById(dto.editoraId())
                .orElseThrow(() -> new EntityNotFoundException("Editora não encontrada"));

        Livro livro = new Livro();
        livro.setTitulo(dto.titulo());
        livro.setIsbn(dto.isbn());
        livro.setAnoPublicacao(dto.anoPublicacao());
        livro.setEditora(editora);

        ResumoLivro resumo = new ResumoLivro();
        resumo.setTexto(dto.resumoTexto());
        resumo.setLivro(livro);

        livro.setResumo(resumo);

        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, LivroRequestDTO dto) {
        Livro livro = buscarPorId(id);

        Editora editora = editoraRepository.findById(dto.editoraId())
                .orElseThrow(() -> new EntityNotFoundException("Editora não encontrada"));

        livro.setTitulo(dto.titulo());
        livro.setIsbn(dto.isbn());
        livro.setAnoPublicacao(dto.anoPublicacao());
        livro.setEditora(editora);

        if (livro.getResumo() == null) {
            ResumoLivro resumo = new ResumoLivro();
            resumo.setLivro(livro);
            livro.setResumo(resumo);
        }

        livro.getResumo().setTexto(dto.resumoTexto());

        return livroRepository.save(livro);
    }

    public void excluir(Long id) {
        Livro livro = buscarPorId(id);
        livroRepository.delete(livro);
    }

    public Livro adicionarAutor(Long livroId, Long autorId) {
        Livro livro = buscarPorId(livroId);

        Autor autor = autorRepository.findById(autorId)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado"));

        livro.getAutores().add(autor);

        return livroRepository.save(livro);
    }
}