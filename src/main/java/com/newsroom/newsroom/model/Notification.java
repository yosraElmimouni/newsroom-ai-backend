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
public class Notification {
    @Id
    private String id;
    private String message;
    private String type;
    private Boolean lu;
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateEnvoi;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
