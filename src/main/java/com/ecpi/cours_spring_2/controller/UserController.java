package com.ecpi.cours_spring_2.controller;

import com.ecpi.cours_spring_2.model.User;
import com.ecpi.cours_spring_2.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
   public String all(Model model){
       var users = userService.findAll();
       model.addAttribute("users", users);
       return "user/index";
   }

   @GetMapping("form")
   public String form(Model model){
        var user = new User();
        model.addAttribute("user", user);
        return "user/create";
   }

   @PostMapping
    public String create(@Valid @ModelAttribute("user") User user, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if (bindingResult.hasErrors()){
            return "user/create";
        }
        userService.create(user);
        redirectAttributes.addFlashAttribute("message", "user created successfully!");
        return "redirect:/users";
   }

    @GetMapping("edit/{id}")
    public String editForm(Model model, @PathVariable("id") Long id){
        var user = userService.find(id);
        model.addAttribute("user", user);
        return "user/edit";
    }

    @PostMapping("update")
    public String update(@Valid @ModelAttribute("user") User user, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if (bindingResult.hasErrors()){
            return "user/edit";
        }
        userService.update(user);
        redirectAttributes.addFlashAttribute("message", "user updated successfully!");
        return "redirect:/users";
    }


    @GetMapping("delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes){
        userService.delete(id);
        redirectAttributes.addFlashAttribute("message", "user deleted successfully!");
        return "redirect:/users";
    }

}
