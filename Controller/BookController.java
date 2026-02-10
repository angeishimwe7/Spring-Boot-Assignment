package com.libraymanagement.libraybookmanagement.Controller;

import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.libraymanagement.libraybookmanagement.model.Book;

@RestController
@RequestMapping ("/getlist")
public class BookController {
    List<Book> names = new ArrayList<>(Arrays.asList(
        new Book(1L, "Clean Code", "Robert Martin", "978-0132350884", 2008),
        new Book(2L, "Java Basic Book", "Unknown", "111-222-333", 2021),
        new Book(3L, "Object oriented Book", "Unknown", "444-555-666", 2022)
    ));

    @GetMapping (value = "/book")
    public List<Book> getNames(){
        return names;
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        for (Book book : names) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    @GetMapping("/Search")
    public Book getBookByName(@RequestParam String name) {
        for (Book book : names) {
            if (book.getTitle().equalsIgnoreCase(name)) {
                return book;
            }
        }
            return null;
        }

        @PostMapping
    public Book addBook(@RequestBody Book newBook) {
        names.add(newBook);
        return newBook;
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        boolean removed = names.removeIf(book -> book.getId().equals(id));
        return removed ? "Book deleted successfully" : "Book not found";
    }
}
