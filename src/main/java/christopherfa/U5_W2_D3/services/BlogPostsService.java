package christopherfa.U5_W2_D3.services;

import christopherfa.U5_W2_D3.entities.Author;
import christopherfa.U5_W2_D3.entities.BlogPost;
import christopherfa.U5_W2_D3.exceptions.NotFoundException;
import christopherfa.U5_W2_D3.payloads.NewBlogPostPayload;
import christopherfa.U5_W2_D3.repositories.BlogPostsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class BlogPostsService {

    @Autowired
    private BlogPostsRepository blogPostsRepo;

    @Autowired
    private AuthorService authorService;

    // 1. FIND ALL con Paginazione e Ordinamento
    public Page<BlogPost> findAll(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return this.blogPostsRepo.findAll(pageable);
    }

    public BlogPost save(NewBlogPostPayload body) {
        // autore tramite ID
        Author author = authorService.findById(body.getAuthorId());

        BlogPost newPost = new BlogPost();
        newPost.setCategoria(body.getCategoria());
        newPost.setTitolo(body.getTitolo());
        newPost.setContenuto(body.getContenuto());
        newPost.setTempoDiLettura(body.getTempoDiLettura());
        newPost.setCover("https://picsum.photos/200/300");
        newPost.setAuthor(author);

        return this.blogPostsRepo.save(newPost); // ID generato automaticamente dal DB
    }

    // 3. FIND BY ID
    public BlogPost findById(long id) {
        return this.blogPostsRepo.findById(id)
                .orElseThrow(() -> new NotFoundException(id)); // Gestione errore centralizzata
    }

    // 4. UPDATE
    public BlogPost findByIdAndUpdate(long id, NewBlogPostPayload body) {
        BlogPost found = this.findById(id);

        found.setTitolo(body.getTitolo());
        found.setCategoria(body.getCategoria());
        found.setContenuto(body.getContenuto());
        found.setTempoDiLettura(body.getTempoDiLettura());
        Author author = authorService.findById(body.getAuthorId());
        found.setAuthor(author);

        return this.blogPostsRepo.save(found);
    }

    // 5. DELETE
    public void findByIdAndDelete(long id) {
        BlogPost found = this.findById(id);
        this.blogPostsRepo.delete(found);
    }
}