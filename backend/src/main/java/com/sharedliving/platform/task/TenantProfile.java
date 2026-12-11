package com.sharedliving.platform.task;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.OneToOne;
import jakarta.persistence.ManyToOne;

@Entity
public class TenantProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    private User user;
    @ManyToOne
    private Flat flat;

    public TenantProfile() {
    }

    public Long getId() {
        return id;
    }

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
