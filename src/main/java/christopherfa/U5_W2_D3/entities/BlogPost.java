package christopherfa.U5_W2_D3.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "blog_posts")
public class BlogPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String categoria;
    private String titolo;
    private String cover;
    @Column(columnDefinition = "TEXT")
    private String contenuto;
    private int tempoDiLettura;

    @ManyToOne // Relazione unidirezionale verso Author
    @JoinColumn(name = "author_id")
    private Author author;
}