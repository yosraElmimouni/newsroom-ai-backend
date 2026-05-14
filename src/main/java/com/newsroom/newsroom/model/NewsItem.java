package com.newsroom.newsroom.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale.Category;

import com.newsroom.newsroom.model.enums.CategorieNews;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewsItem {



    @Id
    private String id;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    @Enumerated(EnumType.STRING)
    private CategorieNews categorie;
//url exact du new
    private String url;
    private LocalDate datePublication;

    @ManyToOne
    @JoinColumn(name = "source_id")
    private Source source;

    @ManyToMany(mappedBy = "newsItems")
    private List<Article> articles;
}