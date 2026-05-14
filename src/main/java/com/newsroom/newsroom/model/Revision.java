package com.newsroom.newsroom.model;


import jakarta.persistence.*;
import java.util.Date;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Revision {
    @Id
    private String id;
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateRevision;
    private String commentaire;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "article_id")
    private Article article;

}
