package com.literalura.service;

import com.literalura.api.GutendexClient;
import com.literalura.dto.GutendexAuthorDTO;
import com.literalura.dto.GutendexBookDTO;
import com.literalura.dto.GutendexResponseDTO;
import com.literalura.model.Author;
import com.literalura.model.Book;
import com.literalura.repository.AuthorRepository;
import com.literalura.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CatalogService {

    private final GutendexClient gutendexClient;
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public CatalogService(GutendexClient gutendexClient, BookRepository bookRepository, AuthorRepository authorRepository) {
        this.gutendexClient = gutendexClient;
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public Optional<Book> searchAndSaveBookByTitle(String title) {
        GutendexResponseDTO response = gutendexClient.searchBooksByTitle(title);
        if (response.results() == null || response.results().isEmpty()) {
            return Optional.empty();
        }

        GutendexBookDTO dto = response.results().get(0);

        Optional<Book> existingBook = bookRepository.findByGutendexId(dto.id());
        if (existingBook.isPresent()) {
            return existingBook;
        }

        Author author = mapAndSaveAuthor(dto.authors());

        Book book = new Book();
        book.setGutendexId(dto.id());
        book.setTitle(dto.title() != null ? dto.title().trim() : "Sin titulo");
        book.setLanguage(resolveLanguage(dto.languages()));
        book.setDownloadCount(dto.downloadCount() != null ? dto.downloadCount() : 0);
        book.setAuthor(author);

        return Optional.of(bookRepository.save(book));
    }

    public List<Book> listAllBooks() {
        return bookRepository.findAll();
    }

    public List<Author> listAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Author::getName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Author> listAuthorsAliveInYear(Integer year) {
        List<Author> withDeathYear = authorRepository
                .findByBirthYearLessThanEqualAndDeathYearGreaterThanEqual(year, year);
        List<Author> withoutDeathYear = authorRepository
                .findByBirthYearLessThanEqualAndDeathYearIsNull(year);

        return java.util.stream.Stream.concat(withDeathYear.stream(), withoutDeathYear.stream())
                .distinct()
                .sorted(Comparator.comparing(Author::getName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Book> listBooksByLanguage(String language) {
        return bookRepository.findByLanguageIgnoreCase(language);
    }

    public Map<String, Long> countBooksBySelectedLanguages() {
        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("en", bookRepository.countByLanguageIgnoreCase("en"));
        stats.put("es", bookRepository.countByLanguageIgnoreCase("es"));
        return stats;
    }

    private Author mapAndSaveAuthor(List<GutendexAuthorDTO> authors) {
        if (authors == null || authors.isEmpty()) {
            return authorRepository.findByNameIgnoreCase("Autor desconocido")
                    .orElseGet(() -> {
                        Author unknownAuthor = new Author();
                        unknownAuthor.setName("Autor desconocido");
                        return authorRepository.save(unknownAuthor);
                    });
        }

        GutendexAuthorDTO dto = authors.get(0);
        String name = dto.name() != null && !dto.name().isBlank() ? dto.name().trim() : "Autor desconocido";

        return authorRepository.findByNameIgnoreCase(name)
                .orElseGet(() -> {
                    Author author = new Author();
                    author.setName(name);
                    author.setBirthYear(dto.birthYear());
                    author.setDeathYear(dto.deathYear());
                    return authorRepository.save(author);
                });
    }

    private String resolveLanguage(List<String> languages) {
        if (languages == null || languages.isEmpty() || languages.get(0) == null || languages.get(0).isBlank()) {
            return "n/a";
        }
        return languages.get(0).trim().toLowerCase();
    }
}
