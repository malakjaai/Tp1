package com.example.demo.service;

import com.example.demo.entities.AppRole;
import com.example.demo.entities.Utilisateur;

public interface CompteUtilisateurService {
    Utilisateur addNewUser(String username, String password, String email, String confirmation);
    AppRole addNewRole(String role);
    void addRoleToUser(String username, String role);
    void removeRoleFromUser(String username, String role);
    Utilisateur loadUserByUsername(String username);
}
