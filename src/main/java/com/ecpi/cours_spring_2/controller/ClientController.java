package com.ecpi.cours_spring_2.controller;

import com.ecpi.cours_spring_2.model.Client;
import com.ecpi.cours_spring_2.service.ClientService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
   public String all(Model model){
       var clients = clientService.findAll();
       model.addAttribute("clients", clients);
       return "client/index";
   }

   @GetMapping("form")
   public String form(Model model){
        var client = new Client();
        model.addAttribute("client", client);
        return "client/create";
   }

   @PostMapping
    public String create(@Valid @ModelAttribute("client") Client client, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if (bindingResult.hasErrors()){
            return "client/create";
        }
        clientService.create(client);
        redirectAttributes.addFlashAttribute("message", "client created successfully!");
        return "redirect:/clients";
   }

    @GetMapping("edit/{id}")
    public String editForm(Model model, @PathVariable("id") Long id){
        var client = clientService.find(id);
        model.addAttribute("client", client);
        return "client/edit";
    }

    @PostMapping("update")
    public String update(@Valid @ModelAttribute("client") Client client, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if (bindingResult.hasErrors()){
            return "client/edit";
        }
        clientService.update(client);
        redirectAttributes.addFlashAttribute("message", "client updated successfully!");
        return "redirect:/clients";
    }


    @GetMapping("delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes){
        clientService.delete(id);
        redirectAttributes.addFlashAttribute("message", "client deleted successfully!");
        return "redirect:/clients";
    }

}
