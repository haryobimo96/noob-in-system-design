package com.noobinsystemdesign.authservice.entities;

import com.noobinsystemdesign.authservice.constants.Entities;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity(name = Entities.ENTITY_ROLE_PERMISSION)
@Getter
@Setter
@ToString
public class RolePermission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = Entities.COLUMN_ROLE_ID)
    @ToString.Exclude
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = Entities.COLUMN_PERMISSION_ID)
    @ToString.Exclude
    private Permission permission;
}
