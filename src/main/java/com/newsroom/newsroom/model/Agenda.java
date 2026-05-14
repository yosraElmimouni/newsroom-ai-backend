package com.newsroom.newsroom.model;

import com.newsroom.newsroom.model.enums.Importance;
import com.newsroom.newsroom.model.enums.TypeEvenement;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agenda {

    @Id
    private String id;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String resume;

    @Enumerated(EnumType.STRING)
    private TypeEvenement categorie;

    @Enumerated(EnumType.STRING)
    private Importance importance;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private String lieu;

    @ManyToOne
    @JoinColumn(name = "source_id")
    private Source source;
}