package com.example.demo.web;

import jakarta.validation.Valid;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.ui.Model;
import com.example.demo.entities.Client;
import com.example.demo.repositories.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ClientController {

    private final ClientRepository clientRepository;


    @GetMapping({"/user/index","/"})
    public String ListeClients(Model model,@RequestParam(required = false,defaultValue = "") String keyword) {
        List<Client> clients=clientRepository.findClientByNomContains(keyword);


        model.addAttribute("clients",clients);
        model.addAttribute("keyword",keyword);
        return "ListeClients";
    }


    @GetMapping("/admin/supprimerClient")
    public String supprimerClient(@RequestParam Long id) {
        clientRepository.deleteById(id);
        return "redirect:/user/index";
    }


    @GetMapping("/admin/nouveauClient")
    public String ajouterClient(Model model) {
        model.addAttribute("client",new Client());
        return "NouveauClient";
    }


    @PostMapping("/admin/enregisterClient")
    public String enregisterClient(@Valid Client client, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) { return "NouveauClient"; }
          clientRepository.save(client);
        return "redirect:/user/index";
    }


    @GetMapping("/admin/editerClient")
    public String editerClient(@RequestParam Long id,Model model) {
        Client client = clientRepository.findById(id).get();
        model.addAttribute("client",client);
        return "EditClient";
    }



}