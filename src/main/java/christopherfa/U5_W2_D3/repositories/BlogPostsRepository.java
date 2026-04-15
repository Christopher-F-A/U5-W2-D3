package christopherfa.U5_W2_D3.repositories;

import christopherfa.U5_W2_D3.entities.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogPostsRepository extends JpaRepository<BlogPost, Long> {
}