package uz.pdp.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HttpServletBean;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.dto.Book;
import uz.pdp.exeptions.BookNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

@Controller
@RequestMapping("/books")
public class BookController {
    private final MessageSource messageSource;
    private final AtomicInteger bookIdCounter = new AtomicInteger(1);

    private final List<Book> books = new ArrayList<>() {
        {
            add(new Book(bookIdCounter.getAndIncrement(), "1984", "George Orwell"));
            add(new Book(bookIdCounter.getAndIncrement(), "Otgan Kunlar", "Abdulla Qodiriy"));
            add(new Book(bookIdCounter.getAndIncrement(), "Onta Negir Bolasi", "Agata Kristi"));
        }
    };

    public BookController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @GetMapping("")
    public String allBooks(Model model) {
        model.addAttribute("books", books);
        return "books";
    }

    @GetMapping("/{bookId}")
    public String getBookId(@PathVariable(name = "bookId") Integer bookId, Model model,
                            @CookieValue(name = "language", required = false) String langCookie,
                            @RequestParam(name = "lang", required = false) String language) {
//        throw new ArrayIndexOutOfBoundsException("Custom exception for global handler");

        String lang = Objects.requireNonNullElse(language, langCookie != null ? langCookie : "uz");
        String errorMessage = messageSource.getMessage("book.not.found.error", new Object[]{bookId}, Locale.forLanguageTag(lang));

        Book book = books.stream()
                .filter(b -> b.getId().equals(bookId))
                .findFirst()
                .orElseThrow(
                        () -> new BookNotFoundException(errorMessage)
                );
        model.addAttribute("book", book);
        return "book-detail";
    }

    @GetMapping("/create")
    public String createBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "book-create";
    }

    @PostMapping("/create")
    public String createBookSubmit(@ModelAttribute Book book, Model model) {
        Book newBook = Book.builder()
                .id(bookIdCounter.getAndIncrement())
                .title(book.getTitle())
                .author(book.getAuthor())
                .build();
        books.add(newBook);

        model.addAttribute("books", book);
        return "books";
    }
}
