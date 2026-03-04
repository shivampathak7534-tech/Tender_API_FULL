package com.example.tendermanagementNew.models;

import jakarta.persistence.*;

@Entity
public class RoleModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    //postman se id nhi dalni hogi
    @Column(name = "roleid")
    private Integer id;
    @Column(name = "rolename")
    private String rolename;

    public RoleModel() {
    }

    public RoleModel(String rolename) {
        this.rolename = rolename;
    }

    public RoleModel(Integer id, String rolename) {
        this.id = id;
        this.rolename = rolename;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRolename() {
        return rolename;
    }

    public void setRolename(String rolename) {
        this.rolename = rolename;
    }

    @Override
    public String toString() {
        return "RoleModel{" +
                "id=" + id +
                ", rolename='" + rolename + '\'' +
                '}';
    }
}
