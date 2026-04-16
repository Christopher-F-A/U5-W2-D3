package christopherfa.U5_W2_D3.controllers;

import christopherfa.U5_W2_D3.entities.Author;
import christopherfa.U5_W2_D3.payloads.NewAuthorPayload;
import christopherfa.U5_W2_D3.services.AuthorService;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorsController {
    private final AuthorService authorsService;

    public AuthorsController(AuthorService authorsService) {
        this.authorsService = authorsService;
    }

    // GET
    @GetMapping
    public List<Author> findAll() {
        return this.authorsService.findAll();
    }

    // POST
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author createAuthor(@RequestBody @Validated NewAuthorPayload body, BindingResult validation) throws BadRequestException {
        if(validation.hasErrors()) {
            throw new BadRequestException((Throwable) validation.getAllErrors());
        }
        return this.authorsService.save(body);
    }

    // GET by ID
    @GetMapping("/{authorId}")
    public Author getAuthorById(@PathVariable long authorId) {
        return this.authorsService.findById(authorId);
    }

    // PUT
    @PutMapping("/{authorId}")
    public Author getAuthorByIdAndUpdate(@PathVariable long authorId, @RequestBody NewAuthorPayload body) {
        return this.authorsService.findByIdAndUpdate(authorId, body);
    }

    // DELETE
    @DeleteMapping("/{authorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void getAuthorByIdAndDelete(@PathVariable long authorId) {
        this.authorsService.findByIdAndDelete(authorId);
    }
}