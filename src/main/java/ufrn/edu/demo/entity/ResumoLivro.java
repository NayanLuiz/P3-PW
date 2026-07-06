package ufrn.edu.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "resumos_livros")
@Data
@EqualsAndHashCode(exclude = "livro")
@ToString(exclude = "livro")
@NoArgsConstructor
@AllArgsConstructor
public class ResumoLivro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String texto;

    @OneToOne
    @JoinColumn(name = "livro_id", unique = true)
    private Livro livro;

}