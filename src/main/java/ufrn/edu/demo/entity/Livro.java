package ufrn.edu.demo.entity;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "livros")
@Audited
@AuditTable(value = "livros_aud")
@Data
@EqualsAndHashCode(exclude = {"editora", "resumo", "autores"})
@ToString(exclude = {"editora", "resumo", "autores"})
@NoArgsConstructor
@AllArgsConstructor
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String isbn;

    private Integer anoPublicacao;

    @ManyToOne
    @JoinColumn(name = "editora_id")
    @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
    private Editora editora;

    @OneToOne(mappedBy = "livro", cascade = CascadeType.ALL, orphanRemoval = true)
    @NotAudited
    private ResumoLivro resumo;

    @ManyToMany
    @JoinTable(
            name = "livros_autores",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    @NotAudited
    private Set<Autor> autores = new HashSet<>();

}