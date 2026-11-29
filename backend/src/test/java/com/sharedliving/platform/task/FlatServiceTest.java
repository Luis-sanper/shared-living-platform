package com.sharedliving.platform.task;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FlatServiceTest {

    @Test
    void shouldAddTenantToFlat() {
        FlatService flatService = new FlatService();

        User user = new User(1L, "Luis", "luis@test.com");
        TenantProfile tenant = new TenantProfile(user);

        Flat flat = new Flat(1L, "Test Flat", null, "Description");

        flatService.addTenantToFlat(flat, tenant);

        assertEquals(flat, tenant.getFlat());
        assertTrue(flat.getTenants().contains(tenant));
    }

    @Test
    void shouldRemoveTenantFromFlat() {
        FlatService flatService = new FlatService();

        User user = new User(1L, "Luis", "luis@test.com");
        TenantProfile tenant = new TenantProfile(user);

        Flat flat = new Flat(1L, "Test Flat", null, "Description");

        flatService.addTenantToFlat(flat, tenant);
        flatService.removeTenant(flat, tenant);

        assertNull(tenant.getFlat());
        assertFalse(flat.getTenants().contains(tenant));
    }

}
