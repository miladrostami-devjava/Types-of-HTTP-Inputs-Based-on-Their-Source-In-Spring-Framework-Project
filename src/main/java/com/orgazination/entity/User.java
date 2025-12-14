package com.orgazination.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.orgazination.enums.Role;
import com.orgazination.helper.SingleOrListDeserializer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private Integer age;

    @Column(unique = true)
    private String email;

    private Boolean active;
    private LocalDateTime registeredAt;

    @Enumerated(EnumType.STRING)
    private Role role;

    @ElementCollection
    @JsonDeserialize(using = SingleOrListDeserializer.class)
    private List<String> tags = new ArrayList<>();

    @ElementCollection
    private Map<String, String> metadata = new HashMap<>();

    @ManyToOne
    @JoinColumn(name = "organization_id")
    @JsonIgnore
    private Organization organization;

    @ManyToMany
    @JoinTable(
            name = "users_permissions",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    @JsonIgnore
    private Set<Permission> permissions = new HashSet<>();

}
