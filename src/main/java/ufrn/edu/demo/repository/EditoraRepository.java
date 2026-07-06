package ufrn.edu.demo.repository;

import ufrn.edu.demo.entity.Editora;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EditoraRepository extends JpaRepository<Editora, Long> {
}