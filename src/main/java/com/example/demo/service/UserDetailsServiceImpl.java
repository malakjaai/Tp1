package com.example.demo.service;

import com.example.demo.entities.Utilisateur;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;



@Service
@AllArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private CompteUtilisateurService compteUtilisateurService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Utilisateur Utilisateur = compteUtilisateurService.loadUserByUsername(username);

        if (Utilisateur == null)
            throw new UsernameNotFoundException(username+" not found");

        UserDetails userDetails = User
                .withUsername(Utilisateur.getUsername())
                .password(Utilisateur.getPassword())
                .roles(Utilisateur.getRoles().stream()
                 .map(role->role.getRole()).toArray(String[]::new))
                .build();

        return userDetails;
    }
}
