package com.jesben.api_backend.controller;

import com.jesben.api_backend.entity.Article;
import com.jesben.api_backend.service.ArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Article> create(@RequestBody Article article) {
        return ResponseEntity.status(201).body(service.create(article));
    }

    // GET ALL + FILTER
    @GetMapping
    public ResponseEntity<List<Article>> getAll(
            @RequestParam(required = false) String categorie,
            @RequestParam(required = false) String auteur
    ) {
        return ResponseEntity.ok(service.getAll(categorie, auteur));
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Article> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Article> update(
            @PathVariable Long id,
            @RequestBody Article article
    ) {
        return ResponseEntity.ok(service.update(id, article));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Article supprimé");
    }

    // SEARCH
    @GetMapping("/search")
    public ResponseEntity<List<Article>> search(@RequestParam String query) {
        return ResponseEntity.ok(service.search(query));
    }
}