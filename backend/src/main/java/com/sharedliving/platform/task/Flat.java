package com.sharedliving.platform.task;

import java.util.ArrayList;
import java.util.List;

public class Flat {

    private long id;
    private String name;
    private LandLordProfile landlord;
    private String description;

    private List<TenantProfile> tenants = new ArrayList<>();
    private List<HouseholdTask> tasks = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();

    public Flat(long id, String name, LandLordProfile landlord, String description){
        this.id = id;
        this.name = name;
        this.landlord = landlord;
        this.description = description;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setLandlord(LandLordProfile landlord){
        this.landlord = landlord;
    }

    public LandLordProfile getLandlord(){
        return landlord;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

    public List<TenantProfile> getTenants(){
        return tenants;
    }

    public List<HouseholdTask> getTasks(){
        return tasks;
    }

    public List<Room> getRooms(){
        return rooms;
    }

    public void addTenant(TenantProfile tenant){
        tenants.add(tenant);
    }

    public void removeTenant(TenantProfile tenant){
        tenants.remove(tenant);
    }

    public void addTask(HouseholdTask task){
        tasks.add(task);
    }

    public void removeTask(HouseholdTask task){
        tasks.remove(task);
    }

    public void addRoom(Room room){
        rooms.add(room);
    }

    public void removeRoom(Room room){
        rooms.remove(room);
    }



}
