package com.sharedliving.platform.task;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.OneToOne;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @OneToOne
    private TenantProfile tenant;
    private String description;

    public Room() {
    }

    public Room(Long id, String name, TenantProfile tenant, String description){
        this.id = id;
        this.name = name;
        this.tenant = null;
        this.description = description;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

    public TenantProfile getTenant(){
        return tenant;
    }

    public void assignTenant(TenantProfile tenant){
        if(tenant == null){
            throw new IllegalArgumentException("Tenant cannot be null.");
        }
        if(this.tenant != null) {
            throw new IllegalStateException("Room is already occupied.");
        }
        this.tenant = tenant;
    }

    public void removeTenant(){
        this.tenant = null;
    }

}
