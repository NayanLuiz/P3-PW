package ufrn.edu.demo.repository;

import ufrn.edu.demo.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}