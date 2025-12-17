package com.example.demo;

import com.example.demo.entities.Client;
import com.example.demo.repositories.ClientRepository;
import com.example.demo.service.CompteUtilisateurService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;

@SpringBootApplication

public class GestionClientsApplication {


    public static void main(String[] args) {
        SpringApplication.run(GestionClientsApplication.class, args);
    }
    @Bean
    CommandLineRunner start(ClientRepository clientRepository) {
        return args -> {
         clientRepository.save(Client.builder()
                         .nom("jaai")
                         .age(20)
                 .build());
            clientRepository.save(Client.builder()
                    .nom("mhari")
                    .age(20)
                    .build());
            clientRepository.findAll().forEach(c  -> System.out.println(c));
        };
    }





   @Bean
    CommandLineRunner userDetailsPersonal(CompteUtilisateurService compteUtilisateurService) {
       return args -> {
           compteUtilisateurService.addNewRole("USER");
           compteUtilisateurService.addNewRole("ADMIN");
           compteUtilisateurService.addNewUser(
                   "user1", "1234", "user1@gmail.com", "1234"
           );
           compteUtilisateurService.addNewUser(
                   "user2", "1234", "user2@gmail.com", "1234"
           );
           compteUtilisateurService.addNewUser(
                   "admin", "1234", "admin@gmail.com", "1234"
           );
           compteUtilisateurService.addRoleToUser("user1", "USER");
           compteUtilisateurService.addRoleToUser("user2", "USER");
           compteUtilisateurService.addRoleToUser("admin", "USER");
           compteUtilisateurService.addRoleToUser("admin", "ADMIN");

       };
   }





   @Bean
    static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
