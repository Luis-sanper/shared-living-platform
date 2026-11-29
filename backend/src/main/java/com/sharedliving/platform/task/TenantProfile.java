package com.sharedliving.platform.task;

public class TenantProfile {

    private User user;
    private Flat flat;

    public TenantProfile(User user){
        this.user = user;
    }

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user = user;
    }

    public Flat getFlat(){
        return flat;
    }

    public void joinFlat(Flat flat){
        this.flat = flat;
    }

    public void leaveFlat(){
        this.flat = null;
    }

}
