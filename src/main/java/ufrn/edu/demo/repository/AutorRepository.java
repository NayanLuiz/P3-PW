package ufrn.edu.demo.repository;

import ufrn.edu.demo.entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}