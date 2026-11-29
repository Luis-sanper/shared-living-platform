package com.sharedliving.platform.task;
import java.util.ArrayList;
import java.util.List;

public class LandLordProfile {

    private User user;
    private List<Flat> managedFlats = new ArrayList<>();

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
