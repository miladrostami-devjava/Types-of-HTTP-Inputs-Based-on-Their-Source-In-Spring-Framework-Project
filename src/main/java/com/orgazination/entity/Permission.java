package com.orgazination.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.orgazination.enums.PermissionLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "permission")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;

    @Enumerated(EnumType.STRING)
    private PermissionLevel level;

    // Many-to-Many with Users
    @ManyToMany(mappedBy = "permissions")
    @JsonIgnore
    private Set<User> users = new HashSet<>();
}
