package christopherfa.U5_W2_D3.controllers;

import christopherfa.U5_W2_D3.entities.BlogPost;
import christopherfa.U5_W2_D3.payloads.NewBlogPostPayload;
import christopherfa.U5_W2_D3.services.BlogPostsService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostsController {
    private final BlogPostsService blogPostsService;

    public BlogPostsController(BlogPostsService blogPostsService) {
        this.blogPostsService = blogPostsService;
    }

    @GetMapping
    public Page<BlogPost> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return this.blogPostsService.findAll(page, size, sortBy);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogPost createPost(@RequestBody NewBlogPostPayload body) {
        return this.blogPostsService.save(body);
    }

    @GetMapping("/{postId}")
    public BlogPost findById(@PathVariable long postId) {
        return this.blogPostsService.findById(postId);
    }

    @PutMapping("/{postId}")
    public BlogPost findByIdAndUpdate(@PathVariable long postId, @RequestBody NewBlogPostPayload body) {
        return this.blogPostsService.findByIdAndUpdate(postId, body);
    }

    @DeleteMapping("/{postId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable long postId) {
        this.blogPostsService.findByIdAndDelete(postId);
    }
}