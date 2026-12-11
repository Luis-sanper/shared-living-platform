package com.sharedliving.platform.task;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Flat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @ManyToOne
    private LandLordProfile landlord;
    private String description;

    @OneToMany(mappedBy = "flat")
    private List<TenantProfile> tenants = new ArrayList<>();
    @OneToMany(mappedBy = "flat")
    private List<HouseholdTask> tasks = new ArrayList<>();
    @OneToMany
    private List<Room> rooms = new ArrayList<>();

    public Flat() {
    }

    public Flat(Long id, String name, LandLordProfile landlord, String description){
        this.id = id;
        this.name = name;
        this.landlord = landlord;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void removeAllTenants() {
        tenants.clear();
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
