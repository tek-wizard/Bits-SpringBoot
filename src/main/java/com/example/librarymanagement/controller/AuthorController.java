package com.example.librarymanagement.controller;

import com.example.librarymanagement.entity.Author;
import com.example.librarymanagement.exception.DuplicateResourceException;
import com.example.librarymanagement.service.AuthorService;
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
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public String listAuthors(Model model) {
        model.addAttribute("authors", authorService.listAll());
        return "authors";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        populateFormModel(model, new Author(), false);
        return "author-form";
    }

    @PostMapping
    public String createAuthor(@Valid @ModelAttribute("author") Author author,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            addValidationErrors(model, bindingResult);
            populateFormModel(model, author, false);
            return "author-form";
        }

        try {
            authorService.create(author);
            redirectAttributes.addFlashAttribute("successMessage", "Author created successfully.");
            return "redirect:/authors";
        } catch (DuplicateResourceException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            populateFormModel(model, author, false);
            return "author-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        populateFormModel(model, authorService.getById(id), true);
        return "author-form";
    }

    @PostMapping("/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            addValidationErrors(model, bindingResult);
            author.setId(id);
            populateFormModel(model, author, true);
            return "author-form";
        }

        try {
            authorService.update(id, author);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully.");
            return "redirect:/authors";
        } catch (DuplicateResourceException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            author.setId(id);
            populateFormModel(model, author, true);
            return "author-form";
        }
    }

    private void populateFormModel(Model model, Author author, boolean editMode) {
        model.addAttribute("author", author);
        model.addAttribute("editMode", editMode);
        model.addAttribute("pageTitle", editMode ? "Update Author" : "Add Author");
        model.addAttribute("submitLabel", editMode ? "Update Author" : "Save Author");
    }

    private void addValidationErrors(Model model, BindingResult bindingResult) {
        List<String> errors = bindingResult.getAllErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();
        model.addAttribute("validationErrors", errors);
    }
}
