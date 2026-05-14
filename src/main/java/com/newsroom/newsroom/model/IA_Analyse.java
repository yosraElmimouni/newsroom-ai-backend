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
public class IA_Analyse {
    @Id
    private String id;
    
    private String question;
    private String resultat;
    private Date dateAnalyse;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User users;


}
