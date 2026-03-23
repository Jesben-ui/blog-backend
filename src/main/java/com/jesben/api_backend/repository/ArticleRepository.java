package com.jesben.api_backend.repository;

import com.jesben.api_backend.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findByCategorie(String categorie);

    List<Article> findByAuteur(String auteur);

    List<Article> findByDate(java.time.LocalDate date);

    List<Article> findByTitreContainingIgnoreCase(String titre);
}