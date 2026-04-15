package christopherfa.U5_W2_D3.services;

import christopherfa.U5_W2_D3.entities.Author;
import christopherfa.U5_W2_D3.exceptions.NotFoundException;
import christopherfa.U5_W2_D3.payloads.NewAuthorPayload;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class AuthorService {
    private final List<Author> authorsList = new ArrayList<>();

    public List<Author> findAll() {
        return this.authorsList;
    }

    public Author save(NewAuthorPayload body) {
        Author newAuthor = new Author();
        newAuthor.setId(new Random().nextLong(10000));
        newAuthor.setNome(body.getNome());
        newAuthor.setCognome(body.getCognome());
        newAuthor.setEmail(body.getEmail());
        newAuthor.setDataDiNascita(body.getDataDiNascita());
        newAuthor.setAvatar("https://ui-avatars.com/api/?name=" + body.getNome() + "+" + body.getCognome());
        this.authorsList.add(newAuthor);
        return newAuthor;
    }

    public Author findById(long id) {
        return this.authorsList.stream()
                .filter(author -> author.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NotFoundException(id));
    }

    public Author findByIdAndUpdate(long id, NewAuthorPayload body) {
        Author found = this.findById(id);
        found.setNome(body.getNome());
        found.setCognome(body.getCognome());
        found.setEmail(body.getEmail());
        found.setDataDiNascita(body.getDataDiNascita());
        found.setAvatar("https://ui-avatars.com/api/?name=" + body.getNome() + "+" + body.getCognome());
        return found;
    }

    public void findByIdAndDelete(long id) {
        Author found = this.findById(id);
        this.authorsList.remove(found);
    }
}