package com.literalura.service;

import com.literalura.model.Author;
import com.literalura.model.Book;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

@Service
public class ConsoleMenuService {

    private final CatalogService catalogService;
    private final Scanner scanner;

    public ConsoleMenuService(CatalogService catalogService) {
        this.catalogService = catalogService;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        int option = -1;

        while (option != 0) {
            printMenu();
            option = readInt("Selecciona una opcion: ");

            switch (option) {
                case 1 -> searchBookByTitle();
                case 2 -> listAllBooks();
                case 3 -> listAllAuthors();
                case 4 -> listAuthorsAliveInYear();
                case 5 -> listBooksByLanguage();
                case 6 -> showBooksByLanguageStats();
                case 0 -> System.out.println("Cerrando LiterAlura...");
                default -> System.out.println("Opcion invalida. Intenta nuevamente.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n======= LiterAlura =======");
        System.out.println("1 - Buscar libro por titulo (API + guardar en BD)");
        System.out.println("2 - Listar todos los libros guardados");
        System.out.println("3 - Listar todos los autores");
        System.out.println("4 - Listar autores vivos en un ano");
        System.out.println("5 - Listar libros por idioma");
        System.out.println("6 - Mostrar estadisticas por idioma (en/es)");
        System.out.println("0 - Salir");
    }

    private void searchBookByTitle() {
        System.out.print("Ingresa el titulo del libro a buscar: ");
        String title = scanner.nextLine().trim();
        if (title.isBlank()) {
            System.out.println("El titulo no puede estar vacio.");
            return;
        }

        try {
            catalogService.searchAndSaveBookByTitle(title)
                    .ifPresentOrElse(
                            this::printBook,
                            () -> System.out.println("No se encontraron resultados en Gutendex.")
                    );
        } catch (Exception e) {
            System.out.println("Error al consultar API/BD: " + e.getMessage());
        }
    }

    private void listAllBooks() {
        List<Book> books = catalogService.listAllBooks();
        if (books.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }
        books.forEach(this::printBook);
    }

    private void listAllAuthors() {
        List<Author> authors = catalogService.listAllAuthors();
        if (authors.isEmpty()) {
            System.out.println("No hay autores registrados.");
            return;
        }

        authors.forEach(this::printAuthor);
    }

    private void listAuthorsAliveInYear() {
        Integer year = readInt("Ingresa el ano a consultar: ");
        List<Author> authors = catalogService.listAuthorsAliveInYear(year);
        if (authors.isEmpty()) {
            System.out.println("No se encontraron autores vivos para el ano " + year + ".");
            return;
        }
        authors.forEach(this::printAuthor);
    }

    private void listBooksByLanguage() {
        System.out.print("Ingresa el idioma (ej: en, es, fr, pt): ");
        String language = scanner.nextLine().trim().toLowerCase();
        if (language.isBlank()) {
            System.out.println("El idioma no puede estar vacio.");
            return;
        }

        List<Book> books = catalogService.listBooksByLanguage(language);
        if (books.isEmpty()) {
            System.out.println("No se encontraron libros para el idioma: " + language);
            return;
        }
        books.forEach(this::printBook);
    }

    private void showBooksByLanguageStats() {
        Map<String, Long> stats = catalogService.countBooksBySelectedLanguages();
        System.out.println("\nCantidad de libros por idioma:");
        stats.forEach((language, count) -> System.out.println("- " + language + ": " + count));
    }

    private Integer readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingresa un numero entero.");
            }
        }
    }

    private void printBook(Book book) {
        System.out.println("\n----- LIBRO -----");
        System.out.println("Titulo: " + book.getTitle());
        System.out.println("Autor: " + book.getAuthor().getName());
        System.out.println("Idioma: " + book.getLanguage());
        System.out.println("Descargas: " + book.getDownloadCount());
        System.out.println("Gutendex ID: " + book.getGutendexId());
    }

    private void printAuthor(Author author) {
        System.out.println("\n----- AUTOR -----");
        System.out.println("Nombre: " + author.getName());
        System.out.println("Nacimiento: " + valueOrUnknown(author.getBirthYear()));
        System.out.println("Fallecimiento: " + valueOrUnknown(author.getDeathYear()));
    }

    private String valueOrUnknown(Integer value) {
        return value != null ? String.valueOf(value) : "Desconocido";
    }
}
