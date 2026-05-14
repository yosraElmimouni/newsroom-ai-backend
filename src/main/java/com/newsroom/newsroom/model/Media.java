package com.newsroom.newsroom.model;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

import com.newsroom.newsroom.model.enums.MediaType;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Media {
    @Id
    private String id;

    @Enumerated(EnumType.STRING)
    private MediaType type;
    private String urlFichier;
    private String titre;
    private String description;
    private String localisation;
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCapture;
    
    @ManyToOne
    @JoinColumn(name = "article_id")
    private Article article;

    @ManyToOne
    private User user;
}
