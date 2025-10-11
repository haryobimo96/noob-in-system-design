package com.noobinsystemdesign.authservice.entities;

import com.noobinsystemdesign.authservice.constants.Entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity(name = Entities.ENTITY_ROLE)
@Getter
@Setter
@ToString
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = Entities.ENTITY_ROLE, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<RolePermission> rolePermissions;

    @CreationTimestamp
    @Column(name = Entities.COLUMN_CREATED_AT,
            nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = Entities.COLUMN_UPDATED_AT)
    private LocalDateTime updatedAt;
}
