package ch.m223.auktionshaus.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String passwordHash;

    private int gold;

    @Enumerated(EnumType.STRING)
    private Role role;

    public AppUser() {
    }

    public AppUser(String username, String passwordHash, int gold, Role role) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.gold = gold;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public int getGold() {
        return gold;
    }

    public Role getRole() {
        return role;
    }
}
