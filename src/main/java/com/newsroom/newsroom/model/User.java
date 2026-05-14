package com.newsroom.newsroom.model;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name = "app_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String statut;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation;

    @ManyToOne
@JoinColumn(name = "role_id")
private Role role;

    @OneToMany(mappedBy = "user")
    private List<Notification> notifications;

    @OneToMany(mappedBy = "user")
    private List<Revision> revisions;

    @OneToMany(mappedBy = "auteur")
    private List<Article> articlesEcrits;

    @OneToMany(mappedBy = "user")
    private List<Media> medias;

    @OneToMany(mappedBy = "AI_Analyse")
    private List<IA_Analyse> chats;

}

