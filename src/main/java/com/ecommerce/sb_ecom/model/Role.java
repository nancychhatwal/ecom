package com.ecommerce.sb_ecom.model;

import jakarta.persistence.*;

@Entity
@Table(name="roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="role_Id")
    private Long roleId;
    @Enumerated(EnumType.STRING) //by default,when an enum is persisted into the DB, it gets persisted as an Integer.But we want it as a string
    private AppRole roleName;

    public Role() {
    }

    public Role(AppRole roleName) {
        this.roleName = roleName;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public AppRole getRoleName() {
        return roleName;
    }

    public void setRoleName(AppRole roleName) {
        this.roleName = roleName;
    }
}
