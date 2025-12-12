package com.literalura.principal;

import com.literalura.model.Author;
import com.literalura.model.Book;
import com.literalura.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Principal implements CommandLineRunner {
    @Autowired
    private BookService bookService;
    
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) {
        showMenu();
    }

    private void showMenu() {
        int option = -1;
        
        while (option != 0) {
            System.out.println("\n=== LITERALURA - Catálogo de Libros ===");
            System.out.println("1. Buscar libro por título");
            System.out.println("2. Listar libros registrados");
            System.out.println("3. Listar autores registrados");
            System.out.println("4. Listar autores vivos en un determinado año");
            System.out.println("5. Listar libros por idioma");
            System.out.println("0. Salir");
            System.out.print("\nElige una opción: ");
            
            try {
                option = Integer.parseInt(scanner.nextLine());
                
                switch (option) {
                    case 1:
                        searchBookByTitle();
                        break;
                    case 2:
                        listRegisteredBooks();
                        break;
                    case 3:
                        listRegisteredAuthors();
                        break;
                    case 4:
                        listAuthorsAliveInYear();
                        break;
                    case 5:
                        listBooksByLanguage();
                        break;
                    case 0:
                        System.out.println("\n¡Hasta luego!");
                        break;
                    default:
                        System.out.println("\nOpción no válida. Por favor, elige una opción del menú.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nPor favor, ingresa un número válido.");
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }
    }

    private void searchBookByTitle() {
        System.out.print("\nIngresa el título del libro a buscar: ");
        String title = scanner.nextLine();
        
        try {
            Book book = bookService.searchBookByTitle(title);
            System.out.println("\n✓ Libro encontrado y registrado:");
            System.out.println(book);
        } catch (Exception e) {
            System.out.println("\n✗ " + e.getMessage());
        }
    }

    private void listRegisteredBooks() {
        List<Book> books = bookService.listAllBooks();
        
        if (books.isEmpty()) {
            System.out.println("\nNo hay libros registrados en la base de datos.");
        } else {
            System.out.println("\n=== Libros Registrados ===");
            books.forEach(book -> {
                System.out.println("\n" + book);
            });
            System.out.println("\nTotal: " + books.size() + " libro(s)");
        }
    }

    private void listRegisteredAuthors() {
        List<Author> authors = bookService.listAllAuthors();
        
        if (authors.isEmpty()) {
            System.out.println("\nNo hay autores registrados en la base de datos.");
        } else {
            System.out.println("\n=== Autores Registrados ===");
            authors.forEach(author -> {
                System.out.println("\n" + author);
            });
            System.out.println("\nTotal: " + authors.size() + " autor(es)");
        }
    }

    private void listAuthorsAliveInYear() {
        System.out.print("\nIngresa el año: ");
        try {
            int year = Integer.parseInt(scanner.nextLine());
            List<Author> authors = bookService.listAuthorsAliveInYear(year);
            
            if (authors.isEmpty()) {
                System.out.println("\nNo se encontraron autores vivos en el año " + year);
            } else {
                System.out.println("\n=== Autores vivos en " + year + " ===");
                authors.forEach(author -> {
                    System.out.println("\n" + author);
                });
                System.out.println("\nTotal: " + authors.size() + " autor(es)");
            }
        } catch (NumberFormatException e) {
            System.out.println("\nPor favor, ingresa un año válido.");
        }
    }

    private void listBooksByLanguage() {
        System.out.print("\nIngresa el idioma (ej: es, en, fr, pt): ");
        String language = scanner.nextLine();
        
        List<Book> books = bookService.listBooksByLanguage(language);
        
        if (books.isEmpty()) {
            System.out.println("\nNo se encontraron libros en el idioma: " + language);
        } else {
            System.out.println("\n=== Libros en " + language.toUpperCase() + " ===");
            books.forEach(book -> {
                System.out.println("\n" + book);
            });
            System.out.println("\nTotal: " + books.size() + " libro(s)");
        }
    }
}

