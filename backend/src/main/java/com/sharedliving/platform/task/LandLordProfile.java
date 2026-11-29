package com.sharedliving.platform.task;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.OneToOne;
import jakarta.persistence.OneToMany;

@Entity
public class LandLordProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    private User user;
    @OneToMany(mappedBy = "landlord")
    private List<Flat> managedFlats = new ArrayList<>();

    public LandLordProfile() {
    }

    public LandLordProfile(User user){
        this.user = user;
    }

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user = user;
    }

    public List<Flat> getManagedFlats(){
        return managedFlats;
    }

    public void addFlat(Flat flat){
        managedFlats.add(flat);
    }

    public void removeFlat(Flat flat){
        managedFlats.remove(flat);
    }

}
