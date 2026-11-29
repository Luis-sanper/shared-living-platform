package com.sharedliving.platform.task;

public class FlatService {

    public void addTenantToFlat(Flat flat,TenantProfile tenant){
        flat.addTenant(tenant);
        tenant.joinFlat(flat);
    }

    public void removeTenant(Flat flat,TenantProfile tenant){
        flat.removeTenant(tenant);
        tenant.leaveFlat();
    }

    public void addFlatToLandlord(LandLordProfile landlord, Flat flat){
        landlord.addFlat(flat);
        flat.setLandlord(landlord);
    }

    public void removeFlat(LandLordProfile landlord, Flat flat){
       if(!landlord.getManagedFlats().contains(flat)){
           throw new IllegalStateException("This landlord does not manage this flat.");
       }
       for(Room room : flat.getRooms()){
           room.removeTenant();
       }

       for(TenantProfile tenant : flat.getTenants()){
           tenant.leaveFlat();
       }

       flat.getTenants().clear();
        landlord.removeFlat(flat);
    }

    public void assignTenantToRoom(Flat flat, Room room,TenantProfile tenant){
        if(!flat.getRooms().contains(room)){
            throw new IllegalArgumentException("This room does not belong to this flat.");
        }
        if(!flat.getTenants().contains(tenant)){
            throw new IllegalStateException("Tenant does not belong to this flat.");
        }
        room.assignTenant(tenant);
    }

    public void removeTenantFromRoom(Flat flat, Room room,TenantProfile tenant){
        if(!flat.getRooms().contains(room)){
            throw new IllegalStateException("This room does not belong to this flat.");
        }
        if(room.getTenant() != tenant ){
            throw new IllegalStateException("This tenant is not assigned to this room");
        }
        room.removeTenant();
    }


}
