package com.newsroom.newsroom.model;


import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

import com.newsroom.newsroom.model.enums.ArticleStatus;
import com.newsroom.newsroom.model.enums.CategorieArticle;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article {
    @Id
    private String id;
    private String titre;
    @Column(columnDefinition = "TEXT")
    private String contenu;

   @Enumerated(EnumType.STRING)
    private ArticleStatus statut;
    private CategorieArticle categorie;
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation;
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateModification;
    @Temporal(TemporalType.TIMESTAMP)
    private Date datePublication;

    @ElementCollection
    private List<String> tags;

    @ManyToOne
    @JoinColumn(name = "auteur_id")
    private User auteur;

    
    @OneToMany(mappedBy = "article", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Media> medias;

    @OneToMany(mappedBy = "article", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Revision> revisions;

    
    @ManyToMany
    @JoinTable(
        name = "article_newsitem",
        joinColumns = @JoinColumn(name = "article_id"),
        inverseJoinColumns = @JoinColumn(name = "newsitem_id")
    )
    private List<NewsItem> newsItems;
}
