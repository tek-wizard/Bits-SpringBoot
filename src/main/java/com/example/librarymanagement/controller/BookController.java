package com.example.librarymanagement.controller;

import com.example.librarymanagement.dto.BookForm;
import com.example.librarymanagement.exception.DuplicateResourceException;
import com.example.librarymanagement.exception.ResourceNotFoundException;
import com.example.librarymanagement.service.AuthorService;
import com.example.librarymanagement.service.BookService;
import jakarta.validation.Valid;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.listAll());
        return "books";
    }

    @GetMapping("/joined-view")
    public String listJoinedData(Model model) {
        model.addAttribute("joinedRows", bookService.listBookAuthorDetails());
        return "book-author-view";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        populateFormModel(model, new BookForm(), false);
        return "book-form";
    }

    @PostMapping
    public String createBook(@Valid @ModelAttribute("bookForm") BookForm bookForm,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            addValidationErrors(model, bindingResult);
            populateFormModel(model, bookForm, false);
            return "book-form";
        }

        try {
            bookService.create(bookForm);
            redirectAttributes.addFlashAttribute("successMessage", "Book created successfully.");
            return "redirect:/books";
        } catch (DuplicateResourceException | ResourceNotFoundException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            populateFormModel(model, bookForm, false);
            return "book-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        populateFormModel(model, BookForm.fromEntity(bookService.getById(id)), true);
        return "book-form";
    }

    @PostMapping("/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("bookForm") BookForm bookForm,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            bookForm.setId(id);
            addValidationErrors(model, bindingResult);
            populateFormModel(model, bookForm, true);
            return "book-form";
        }

        try {
            bookService.update(id, bookForm);
            redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully.");
            return "redirect:/books";
        } catch (DuplicateResourceException | ResourceNotFoundException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            bookForm.setId(id);
            populateFormModel(model, bookForm, true);
            return "book-form";
        }
    }

    private void populateFormModel(Model model, BookForm bookForm, boolean editMode) {
        model.addAttribute("bookForm", bookForm);
        model.addAttribute("authors", authorService.listAll());
        model.addAttribute("editMode", editMode);
        model.addAttribute("pageTitle", editMode ? "Update Book" : "Add Book");
        model.addAttribute("submitLabel", editMode ? "Update Book" : "Save Book");
    }

    private void addValidationErrors(Model model, BindingResult bindingResult) {
        List<String> errors = bindingResult.getAllErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();
        model.addAttribute("validationErrors", errors);
    }
}
