package com.jesben.api_backend.service;

import com.jesben.api_backend.entity.Article;
import com.jesben.api_backend.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    public Article create(Article article) {
        return repository.save(article);
    }

    public List<Article> getAll(String categorie, String auteur) {
        if (categorie != null) return repository.findByCategorie(categorie);
        if (auteur != null) return repository.findByAuteur(auteur);
        return repository.findAll();
    }

    public Article getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article non trouvé"));
    }

    public Article update(Long id, Article updated) {
        Article article = getById(id);

        article.setTitre(updated.getTitre());
        article.setCategorie(updated.getCategorie());

        return repository.save(article);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Article> search(String query) {
        return repository.findByTitreContainingIgnoreCase(query);
    }
}