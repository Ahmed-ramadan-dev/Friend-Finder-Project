package com.spring.boot.Help;

import com.spring.boot.Enums.RoleEnums;
import com.spring.boot.Model.Role;
import com.spring.boot.Repo.Security.RoleRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
public class RoleSeeder implements CommandLineRunner {
    private final RoleRepo roleRepo;

    public RoleSeeder(RoleRepo roleRepo) {
        this.roleRepo = roleRepo;
    }

    @Override
    public void run(String... args) {
        if (roleRepo.findByRoleName(RoleEnums.USER.name()).isEmpty()) {
            Role userRole = new Role();
            userRole.setRoleName(RoleEnums.USER.name());
            roleRepo.save(userRole);
        }


    }
}
