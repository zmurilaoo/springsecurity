package domain;

import jakarta.persistence.*;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "users_id")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "users_id")
    private UUID id;

    @Column(unique = true, nullable = false)
    private String name;

    private String password;

    private Set<Role> roles;




}
