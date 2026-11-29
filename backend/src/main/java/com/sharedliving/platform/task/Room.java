package com.sharedliving.platform.task;

public class Room {

    private Long id;
    private String name;
    private TenantProfile tenant;
    private String description;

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
