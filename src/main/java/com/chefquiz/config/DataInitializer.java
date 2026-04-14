package com.chefquiz.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.chefquiz.model.Chef;
import com.chefquiz.model.Kitchen;
import com.chefquiz.model.Role;
import com.chefquiz.model.User;
import com.chefquiz.repository.ChefRepository;
import com.chefquiz.repository.KitchenRepository;
import com.chefquiz.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadData(UserRepository userRepository,
                               ChefRepository chefRepository,
                               KitchenRepository kitchenRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);

            User chefUser = new User();
            chefUser.setUsername("chef.maria");
            chefUser.setPassword(passwordEncoder.encode("chef123"));
            chefUser.setRole(Role.CHEF);
            userRepository.save(chefUser);

            Chef chef = new Chef();
            chef.setUser(chefUser);
            chef.setName("Maria Gomez");
            chef.setSpecialization("Cocina italiana");
            chef.setAge(31);
            chefRepository.save(chef);

            Kitchen kitchen = new Kitchen();
            kitchen.setRestaurant("Trattoria Central");
            kitchen.setChef(chef);
            kitchen.setCapacity(45);
            kitchenRepository.save(kitchen);
        };
    }
}
