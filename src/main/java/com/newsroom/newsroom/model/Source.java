package com.newsroom.newsroom.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

import com.newsroom.newsroom.model.enums.TypeSource;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Source {




    @Id
    private String id;

    private String nom;

    
//url dela source en generale 
    private String url;

    @Enumerated(EnumType.STRING)
    private TypeSource type;

    private Boolean fiable;

    private String logoUrl;

    private String pays;

    private String langue;

    private LocalDate dateCreation;

    @OneToMany(mappedBy = "source")
    private List<NewsItem> newsItems;

    
}
