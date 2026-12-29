package com.sharedliving.platform.task;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestDataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final FlatRepository flatRepository;
    private final TenantProfileRepository tenantProfileRepository;

    public TestDataLoader(
            UserRepository userRepository,
            FlatRepository flatRepository,
            TenantProfileRepository tenantProfileRepository) {

        this.userRepository = userRepository;
        this.flatRepository = flatRepository;
        this.tenantProfileRepository = tenantProfileRepository;
    }

    @Override
    public void run(String... args) {

        if (tenantProfileRepository.count() == 0) {

            User user = new User(
                    null,
                    "Luis",
                    "luis@test.com"
            );

            User savedUser = userRepository.save(user);

            Flat flat = new Flat(
                    null,
                    "Test Flat",
                    null,
                    "Test description"
            );

            Flat savedFlat = flatRepository.save(flat);

            TenantProfile tenant = new TenantProfile(savedUser);
            tenant.joinFlat(savedFlat);

            TenantProfile savedTenant =
                    tenantProfileRepository.save(tenant);

            System.out.println("TEST TENANT ID: " + savedTenant.getId());
            System.out.println("TEST FLAT ID: " + savedFlat.getId());
        }

    }
}