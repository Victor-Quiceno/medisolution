package com.quiceno.medisolution.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", unique = true)
    private String username;

    @Column(name = "password")
    private String password;

    // Indicadores del estado de la cuenta del usuario para Spring Security:
    @Column(name = "is_enabled")
    private boolean isEnabled; // ¿El usuario está activo/habilitado?

    @Column(name = "account_No_Expired")
    private boolean accountNoExpired; // ¿La cuenta NO ha expirado?

    @Column(name = "acount_No_Locked")
    private boolean accountNoLocked; // ¿La cuenta NO está bloqueada por intentos fallidos?

    @Column(name = "credential_No_Expired")
    private boolean credentialNoExpired; // ¿La contraseña NO ha caducado?

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<RoleEntity> roleList = new HashSet<>();

}
