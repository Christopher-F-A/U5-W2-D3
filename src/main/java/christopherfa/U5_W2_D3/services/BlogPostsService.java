package christopherfa.U5_W2_D3.services;

import christopherfa.U5_W2_D3.entities.BlogPost;
import christopherfa.U5_W2_D3.exceptions.NotFoundException;
import christopherfa.U5_W2_D3.payloads.NewBlogPostPayload;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class BlogPostsService {
    private final List<BlogPost> blogPosts = new ArrayList<>();

    public List<BlogPost> findAll() {
        return this.blogPosts;
    }

    public BlogPost save(NewBlogPostPayload body) {
        BlogPost newPost = new BlogPost();
        newPost.setId(new Random().nextLong(10000));
        newPost.setCategoria(body.getCategoria());
        newPost.setTitolo(body.getTitolo());
        newPost.setContenuto(body.getContenuto());
        newPost.setTempoDiLettura(body.getTempoDiLettura());
        newPost.setCover("https://picsum.photos/200/300");
        this.blogPosts.add(newPost);
        return newPost;
    }

    public BlogPost findById(long id) {
        return this.blogPosts.stream()
                .filter(post -> post.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NotFoundException(id));
    }

    public BlogPost findByIdAndUpdate(long id, NewBlogPostPayload body) {
        BlogPost found = this.findById(id);
        found.setTitolo(body.getTitolo());
        found.setCategoria(body.getCategoria());
        found.setContenuto(body.getContenuto());
        found.setTempoDiLettura(body.getTempoDiLettura());
        return found;
    }

    public void findByIdAndDelete(long id) {
        BlogPost found = this.findById(id);
        this.blogPosts.remove(found);
    }
}