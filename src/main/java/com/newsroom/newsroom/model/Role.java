package com.newsroom.newsroom.model;

import jakarta.persistence.*;

import java.util.List;

import com.newsroom.newsroom.model.enums.Roles;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    @Id
    private String id;
    @Enumerated(EnumType.STRING)
    private Roles nomRole;

    @OneToMany(mappedBy = "role")
    private List<User> users;
    
}