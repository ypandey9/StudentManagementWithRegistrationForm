package com.dt.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment in MySQL
    private Long id;

    @Column(nullable = false, unique = true)
    private String name; // e.g. "ROLE_ADMIN", "ROLE_USER"

    @ManyToMany(mappedBy = "roles") // This matches the User entity's 'roles' field
    private Set<User> users;

    // ---- Constructors ----
    public Role() {}

    public Role(String name) {
        this.name = name;
    }

    // ---- Getters and Setters ----
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }
}
