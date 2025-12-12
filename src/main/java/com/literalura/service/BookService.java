package com.literalura.service;

import com.literalura.dto.AuthorData;
import com.literalura.dto.BookData;
import com.literalura.dto.ResultsData;
import com.literalura.model.Author;
import com.literalura.model.Book;
import com.literalura.repository.AuthorRepository;
import com.literalura.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private AuthorRepository authorRepository;
    
    @Autowired
    private ConsumeApi consumeApi;

    public Book searchBookByTitle(String title) {
        String json = consumeApi.getDataFromApi("?search=" + title.replace(" ", "%20"));
        ResultsData resultsData = consumeApi.getData(json, ResultsData.class);
        
        if (resultsData.results().isEmpty()) {
            throw new RuntimeException("No se encontró ningún libro con el título: " + title);
        }
        
        BookData bookData = resultsData.results().get(0);
        return saveBook(bookData);
    }

    private Book saveBook(BookData bookData) {
        Optional<Book> existingBook = bookRepository.findByTitleContainingIgnoreCase(bookData.title());
        if (existingBook.isPresent()) {
            return existingBook.get();
        }

        if (bookData.authors() == null || bookData.authors().isEmpty()) {
            throw new RuntimeException("El libro no tiene información de autor");
        }

        Author author = getOrCreateAuthor(bookData.authors().get(0));
        
        Book book = new Book();
        book.setTitle(bookData.title());
        book.setAuthor(author);
        book.setLanguages(bookData.languages());
        book.setDownloadCount(bookData.downloadCount());
        
        Book savedBook = bookRepository.save(book);
        author.getBooks().add(savedBook);
        authorRepository.save(author);
        
        return savedBook;
    }

    private Author getOrCreateAuthor(AuthorData authorData) {
        Optional<Author> existingAuthor = authorRepository.findByName(authorData.name());
        
        if (existingAuthor.isPresent()) {
            return existingAuthor.get();
        }
        
        LocalDate birthYear = authorData.birthYear() != null ? 
            LocalDate.of(authorData.birthYear(), 1, 1) : null;
        LocalDate deathYear = authorData.deathYear() != null ? 
            LocalDate.of(authorData.deathYear(), 1, 1) : null;
        
        Author author = new Author(authorData.name(), birthYear, deathYear);
        return authorRepository.save(author);
    }

    public List<Book> listAllBooks() {
        return bookRepository.findAll();
    }

    public List<Author> listAllAuthors() {
        return authorRepository.findAll();
    }

    public List<Author> listAuthorsAliveInYear(int year) {
        return authorRepository.findAuthorsAliveInYear(year);
    }

    public List<Book> listBooksByLanguage(String language) {
        return bookRepository.findByLanguage(language);
    }
}

